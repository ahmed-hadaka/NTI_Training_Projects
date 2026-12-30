package org.hadaka.bankmanagementapi.dto;

import org.hadaka.bankmanagementapi.domain.BankUser;
import org.hadaka.bankmanagementapi.domain.Role;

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
