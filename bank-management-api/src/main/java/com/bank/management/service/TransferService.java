package com.bank.management.service;

import com.bank.management.domain.Account;
import com.bank.management.domain.Transfer;
import com.bank.management.dto.TransferRequest;
import com.bank.management.dto.TransferResponse;
import com.bank.management.exception.InvalidTransferException;
import com.bank.management.exception.ResourceNotFoundException;
import com.bank.management.repository.AccountRepository;
import com.bank.management.repository.TransferRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.access.prepost.PreFilter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class TransferService {

    private final AccountRepository accountRepository;
    private final TransferRepository transferRepository;

    public TransferService(
            AccountRepository accountRepository,
            TransferRepository transferRepository) {
        this.accountRepository = accountRepository;
        this.transferRepository = transferRepository;
    }


    @Transactional
    @PreAuthorize("@accountService.isAccountOwner(#request.fromAccountId(), authentication.name)")
    public TransferResponse transfer(TransferRequest request) {
        return executeSingleTransfer(request);
    }


    @Transactional
    @PreFilter("@accountService.isAccountOwner(filterObject.fromAccountId(), authentication.name)")
    public List<TransferResponse> transferBatch(List<TransferRequest> requests) {
        List<TransferResponse> results = new ArrayList<>();
        for (TransferRequest request : requests) {
            results.add(executeSingleTransfer(request));
        }
        return results;
    }


    @PostAuthorize(
            "hasRole('EMPLOYEE')"
            + " or returnObject.fromOwnerUsername() == authentication.name"
            + " or returnObject.toOwnerUsername() == authentication.name"
    )
    public TransferResponse getTransfer(Long id) {
        Transfer transfer = transferRepository.findWithAccountsById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transfer not found: " + id));
        return TransferResponse.from(transfer);
    }

    private TransferResponse executeSingleTransfer(TransferRequest request) {
        Long fromId = request.fromAccountId();
        Long toId = request.toAccountId();

        if (fromId.equals(toId)) {
            throw new InvalidTransferException("Source and destination accounts must be different");
        }

        // Lock accounts in deterministic ascending ID order to prevent deadlocks
        Long firstLockId = Math.min(fromId, toId);
        Long secondLockId = Math.max(fromId, toId);

        Account firstLocked = accountRepository.findByIdForUpdate(firstLockId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + firstLockId));
        Account secondLocked = accountRepository.findByIdForUpdate(secondLockId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + secondLockId));

        Account fromAccount = fromId.equals(firstLockId) ? firstLocked : secondLocked;
        Account toAccount = toId.equals(firstLockId) ? firstLocked : secondLocked;

        fromAccount.debit(request.amount());
        toAccount.credit(request.amount());

        Transfer transfer = new Transfer(fromAccount, toAccount, request.amount(), request.description());
        Transfer saved = transferRepository.save(transfer);
        return TransferResponse.from(saved);
    }
}
