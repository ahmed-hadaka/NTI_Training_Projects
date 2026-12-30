package com.bank.management.repository;

import com.bank.management.domain.BankUser;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankUserRepository extends JpaRepository<BankUser, Long> {
    Optional<BankUser> findByUsername(String username);
    Optional<BankUser> findByApiKey(String rawApiKey);
}
