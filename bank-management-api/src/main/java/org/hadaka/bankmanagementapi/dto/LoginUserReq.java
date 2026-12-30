package org.hadaka.bankmanagementapi.dto;

public record LoginUserReq(
        String username,
        String password,
        String apiKey
) {}
