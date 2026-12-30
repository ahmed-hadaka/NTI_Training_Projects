package org.hadaka.bankmanagementapi.repository;

import org.hadaka.bankmanagementapi.domain.Transfer;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferRepository extends JpaRepository<Transfer, Long> {

    @EntityGraph(attributePaths = {"fromAccount", "fromAccount.bankUser", "toAccount", "toAccount.bankUser"})
    Optional<Transfer> findWithAccountsById(Long id);
}
