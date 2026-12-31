package org.hadaka.bankmanagementapi.dto;

public record LoginResponse(String token, BankUserResponse bankUserResponse) {
}
