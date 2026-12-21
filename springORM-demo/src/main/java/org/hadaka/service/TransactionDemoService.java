package org.hadaka.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransactionDemoService {

    private final UserService userService;

    public TransactionDemoService(UserService userService) {
        this.userService = userService;
    }

    // isolation = default, propagation = required
    @Transactional
    public void rollbackOuterButKeepInner() {

        // The below method uses propagation level = REQUIRED_NEW so, it will operate inside new transaction.
        userService.createUserInNewTransaction();

        // Force rollback
        throw new IllegalStateException("Demo: rolling back the outer transaction");
    }
}
