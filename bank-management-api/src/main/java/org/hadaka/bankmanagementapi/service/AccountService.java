package org.hadaka.bankmanagementapi.service;

import org.hadaka.bankmanagementapi.domain.Account;
import org.hadaka.bankmanagementapi.domain.AccountStatus;
import org.hadaka.bankmanagementapi.domain.BankUser;
import org.hadaka.bankmanagementapi.dto.AccountResponse;
import org.hadaka.bankmanagementapi.dto.AccountSummaryResponse;
import org.hadaka.bankmanagementapi.dto.CreateAccountRequest;
import org.hadaka.bankmanagementapi.exception.DuplicateAccountNumberException;
import org.hadaka.bankmanagementapi.exception.ResourceNotFoundException;
import org.hadaka.bankmanagementapi.repository.AccountRepository;
import org.hadaka.bankmanagementapi.repository.AccountSpecs;
import org.hadaka.bankmanagementapi.repository.BankUserRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PostFilter;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AccountService {

    private final AccountRepository accountRepository;
    private final BankUserRepository bankUserRepository;

    public AccountService(
            AccountRepository accountRepository,
            BankUserRepository bankUserRepository) {
        this.accountRepository = accountRepository;
        this.bankUserRepository = bankUserRepository;
    }


    @Transactional
    @PreAuthorize("hasRole('EMPLOYEE')")
    public AccountResponse createAccount(CreateAccountRequest request) {
        String normalizedNumber = request.accountNumber().trim();
        if (accountRepository.existsByAccountNumber(normalizedNumber)) {
            throw new DuplicateAccountNumberException(
                    "Account number already exists: " + normalizedNumber
            );
        }
        BankUser owner = bankUserRepository.findById(request.ownerId())
                .orElseThrow(() -> new ResourceNotFoundException("Owner user not found: " + request.ownerId()));

        Account account = new Account(owner, normalizedNumber, request.initialBalance());
        owner.addAccount(account);
        Account saved = accountRepository.save(account);
        return AccountResponse.from(saved);
    }


    @PostAuthorize("hasRole('EMPLOYEE') or returnObject.ownerUsername() == authentication.name")
    public AccountResponse getAccount(Long id) {
        Account account = accountRepository.findWithOwnerById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + id));
        return AccountResponse.from(account);
    }


    @PostFilter("hasRole('EMPLOYEE') or filterObject.ownerUsername() == authentication.name")
    public List<AccountSummaryResponse> getVisibleAccounts() {
        return accountRepository.findAllByOrderByIdAsc().stream()
                .map(AccountSummaryResponse::from)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    public Page<AccountSummaryResponse> searchAccounts(
            AccountStatus status,
            BigDecimal minBalance,
            BigDecimal maxBalance,
            Pageable pageable,
            Authentication auth) {
        Specification<Account> spec = Specification
                .where(AccountSpecs.hasStatus(status))
                .and(AccountSpecs.balanceAtLeast(minBalance))
                .and(AccountSpecs.balanceAtMost(maxBalance));

        boolean isStaff = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")
                        || a.getAuthority().equals("ROLE_EMPLOYEE"));

        if (!isStaff) {
            spec = spec.and(AccountSpecs.ownedBy(auth.getName()));
        }
        return accountRepository.findAll(spec, pageable)
                .map(AccountSummaryResponse::from);
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    public Page<AccountSummaryResponse> searchByOwner(String owner, Pageable pageable) {
        return accountRepository.findByBankUserUsernameContainingIgnoreCase(owner.trim(), pageable)
                .map(AccountSummaryResponse::from);
    }

    public boolean isAccountOwner(Long accountId, String username) {
        if (accountId == null || username == null) {
            return false;
        }
        return accountRepository.existsByIdAndBankUserUsername(accountId, username);
    }
}
