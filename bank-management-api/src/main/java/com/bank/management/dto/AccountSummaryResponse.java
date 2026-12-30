package com.bank.management.dto;

import com.bank.management.domain.Account;
import com.bank.management.domain.AccountStatus;
import com.bank.management.repository.AccountSummaryProjection;
import java.math.BigDecimal;

public record AccountSummaryResponse(
        Long id,
        Long ownerId,
        String ownerUsername,
        String accountNumber,
        BigDecimal balance,
        AccountStatus status
) {
    public static AccountSummaryResponse from(Account account) {
        return new AccountSummaryResponse(
                account.getId(),
                account.getBankUser().getId(),
                account.getBankUser().getUsername(),
                account.getAccountNumber(),
                account.getBalance(),
                account.getStatus()
        );
    }

    public static AccountSummaryResponse from(AccountSummaryProjection projection) {
        return new AccountSummaryResponse(
                projection.getId(),
                projection.getBankUser().getId(),
                projection.getBankUser().getUsername(),
                projection.getAccountNumber(),
                projection.getBalance(),
                projection.getStatus()
        );
    }
}
