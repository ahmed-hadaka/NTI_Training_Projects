package org.hadaka.bankmanagementapi.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record CreateAccountRequest(
        @NotNull(message = "Owner user ID is required")
        Long ownerId,

        @NotBlank(message = "Account number is required")
        @Size(max = 40, message = "Account number must be at most 40 characters")
        String accountNumber,

        @NotNull(message = "Initial balance is required")
        @DecimalMin(value = "0.00", message = "Initial balance cannot be negative")
        @Digits(integer = 17, fraction = 2, message = "Initial balance must have at most 2 decimal places")
        BigDecimal initialBalance
) {}
