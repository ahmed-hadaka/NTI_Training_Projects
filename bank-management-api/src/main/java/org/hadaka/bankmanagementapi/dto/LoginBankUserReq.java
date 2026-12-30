package org.hadaka.bankmanagementapi.dto;

public record LoginBankUserReq(
        String username,
        String password,
        String apiKey
) {}
