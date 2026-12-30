package org.hadaka.bankmanagementapi.dto;

import org.hadaka.bankmanagementapi.domain.Transfer;
import org.hadaka.bankmanagementapi.domain.TransferStatus;
import java.math.BigDecimal;
import java.time.Instant;

public record TransferResponse(
        Long id,
        String reference,
        Long fromAccountId,
        String fromAccountNumber,
        String fromOwnerUsername,
        Long toAccountId,
        String toAccountNumber,
        String toOwnerUsername,
        BigDecimal amount,
        TransferStatus status,
        String description,
        Instant createdAt
) {
    public static TransferResponse from(Transfer transfer) {
        return new TransferResponse(
                transfer.getId(),
                transfer.getReference(),
                transfer.getFromAccount().getId(),
                transfer.getFromAccount().getAccountNumber(),
                transfer.getFromAccount().getBankUser().getUsername(),
                transfer.getToAccount().getId(),
                transfer.getToAccount().getAccountNumber(),
                transfer.getToAccount().getBankUser().getUsername(),
                transfer.getAmount(),
                transfer.getStatus(),
                transfer.getDescription(),
                transfer.getCreatedAt()
        );
    }
}
