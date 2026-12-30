package com.bank.management.dto;

import com.bank.management.domain.BankUser;
import com.bank.management.domain.Role;

public record BankUserResponse(
        Long id,
        String username,
        Role role,
        boolean active
) {
    public static BankUserResponse from(BankUser user) {
        return new BankUserResponse(
                user.getId(),
                user.getUsername(),
                user.getRole(),
                user.isActive()
        );
    }
}
