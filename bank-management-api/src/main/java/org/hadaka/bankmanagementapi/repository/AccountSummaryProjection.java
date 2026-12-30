package org.hadaka.bankmanagementapi.repository;

import org.hadaka.bankmanagementapi.domain.AccountStatus;
import java.math.BigDecimal;

/**
 * Closed interface projection fetching only summary columns + owner id/username.
 */
public interface AccountSummaryProjection {
    Long getId();
    BankUserSummary getBankUser();
    String getAccountNumber();
    BigDecimal getBalance();
    AccountStatus getStatus();

    interface BankUserSummary {
        Long getId();
        String getUsername();
    }
}
