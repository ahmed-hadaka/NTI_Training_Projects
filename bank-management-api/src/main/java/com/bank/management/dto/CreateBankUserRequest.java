package com.bank.management.dto;

import com.bank.management.domain.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateBankUserRequest(
        @NotBlank(message = "Username is required")
        @Size(min = 3, max = 80, message = "Username must be between 3 and 80 characters")
        String username,

        @NotBlank(message = "Password is required")
        @Size(min = 6, max = 100, message = "Password must be at least 6 characters")
        String password,

        String apiKey,

        @NotNull(message = "Role is required (ADMIN, EMPLOYEE, or CUSTOMER)")
        Role role
) {}
