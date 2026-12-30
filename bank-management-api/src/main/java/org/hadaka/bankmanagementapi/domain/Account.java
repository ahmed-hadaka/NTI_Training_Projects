package org.hadaka.bankmanagementapi.domain;

import org.hadaka.bankmanagementapi.exception.InsufficientFundsException;
import org.hadaka.bankmanagementapi.exception.InvalidTransferException;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Entity
@Table(name = "accounts")
public class Account extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bank_user_id", nullable = false, updatable = false)
    private BankUser bankUser;

    @Column(nullable = false, unique = true)
    private String accountNumber;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balance;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private AccountStatus status;

    @Version
    private Long version;

    protected Account() {
    }

    public Account(BankUser bankUser, String accountNumber, BigDecimal initialBalance) {
        this.bankUser = bankUser;
        this.accountNumber = accountNumber;
        this.balance = normalizeAmount(initialBalance);
        this.status = AccountStatus.ACTIVE;
    }

    public void debit(BigDecimal amount) {
        ensureActive("debit");
        BigDecimal normalized = normalizePositiveAmount(amount);
        if (this.balance.compareTo(normalized) < 0) {
            throw new InsufficientFundsException(
                    "Insufficient balance in account " + accountNumber
                            + " (available: " + balance + ", requested: " + normalized + ")"
            );
        }
        this.balance = this.balance.subtract(normalized);
    }

    public void credit(BigDecimal amount) {
        ensureActive("credit");
        BigDecimal normalized = normalizePositiveAmount(amount);
        this.balance = this.balance.add(normalized);
    }

    private void ensureActive(String operation) {
        if (this.status != AccountStatus.ACTIVE) {
            throw new InvalidTransferException(
                    "Cannot " + operation + " account " + accountNumber + " with status " + status
            );
        }
    }

    private static BigDecimal normalizeAmount(BigDecimal value) {
        if (value == null || value.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Balance must be zero or positive");
        }
        return value.setScale(2, RoundingMode.HALF_UP);
    }

    private static BigDecimal normalizePositiveAmount(BigDecimal value) {
        if (value == null || value.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidTransferException("Amount must be greater than zero");
        }
        return value.setScale(2, RoundingMode.HALF_UP);
        // 1.005 -> 1.01
    }

    public Long getId() {
        return id;
    }

    public BankUser getBankUser() {
        return this.bankUser;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }

    public Long getVersion() {
        return version;
    }
}
