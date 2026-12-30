package org.hadaka.bankmanagementapi.repository;

import org.hadaka.bankmanagementapi.domain.Account;
import org.hadaka.bankmanagementapi.domain.AccountStatus;
import java.math.BigDecimal;
import org.springframework.data.jpa.domain.Specification;

public final class AccountSpecs {

    private AccountSpecs() {}

    public static Specification<Account> hasStatus(AccountStatus status) {
        return (root, query, cb) ->
                status == null ? null : cb.equal(root.get("status"), status);
    }
    public static Specification<Account> ownedBy(String username) {
        return (root, query, cb) ->
                cb.equal(root.join("bankUser").get("username"), username);
    }

    public static Specification<Account> balanceAtLeast(BigDecimal minBalance) {
        return (root, query, cb) ->
                minBalance == null ? null : cb.greaterThanOrEqualTo(root.get("balance"), minBalance);
    }

    public static Specification<Account> balanceAtMost(BigDecimal maxBalance) {
        return (root, query, cb) ->
                maxBalance == null ? null : cb.lessThanOrEqualTo(root.get("balance"), maxBalance);
    }
}
