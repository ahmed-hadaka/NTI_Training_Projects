package org.hadaka.bankmanagementapi.repository;

import org.hadaka.bankmanagementapi.domain.Account;
import org.hadaka.bankmanagementapi.domain.AccountStatus;
import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AccountRepository
        extends JpaRepository<Account, Long>, JpaSpecificationExecutor<Account> {

    boolean existsByAccountNumber(String accountNumber);

    boolean existsByIdAndBankUserUsername(Long id, String username);

    Optional<Account> findByAccountNumber(String accountNumber);

    @EntityGraph(attributePaths = "bankUser") // prevents n+1 problem
    Optional<Account> findWithOwnerById(Long id);

    @EntityGraph(attributePaths = "bankUser")
    List<Account> findAllByOrderByIdAsc();

    @Override
    @EntityGraph(attributePaths = "bankUser")
    Page<Account> findAll(Specification<Account> spec, Pageable pageable);

    @Lock(LockModeType.PESSIMISTIC_WRITE)// prevent race condition
    @EntityGraph(attributePaths = "bankUser") // prevent n+1 problem
    @Query("SELECT a FROM Account a WHERE a.id = :id")
    Optional<Account> findByIdForUpdate(@Param("id") Long id);

    Page<AccountSummaryProjection> findByBankUserUsernameContainingIgnoreCase(
            String username, Pageable pageable);

    // flushAutomatically -> runs before query, synch in-memory changes with db(do not delete it)
    // clearAutomatically -> runs after query, clear the persistence context to fetch the new changes from db not from cache.
    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE Account a SET a.status = :targetStatus WHERE a.status = :currentStatus AND a.balance = 0")
    int bulkUpdateZeroBalanceStatus(
            @Param("currentStatus") AccountStatus currentStatus,
            @Param("targetStatus") AccountStatus targetStatus
    );
}
