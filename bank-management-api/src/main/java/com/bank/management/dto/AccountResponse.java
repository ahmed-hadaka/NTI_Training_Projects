package com.bank.management.dto;

import com.bank.management.domain.Account;
import com.bank.management.domain.AccountStatus;
import java.math.BigDecimal;
import java.time.Instant;

public record AccountResponse(
        Long id,
        Long ownerId,
        String ownerUsername,
        String accountNumber,
        BigDecimal balance,
        AccountStatus status,
        Long version,
        Instant createdAt,
        Instant updatedAt,
        String createdBy
) {
    public static AccountResponse from(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getBankUser().getId(),
                account.getBankUser().getUsername(),
                account.getAccountNumber(),
                account.getBalance(),
                account.getStatus(),
                account.getVersion(),
                account.getCreatedAt(),
                account.getUpdatedAt(),
                account.getCreatedBy()
        );
    }
}
