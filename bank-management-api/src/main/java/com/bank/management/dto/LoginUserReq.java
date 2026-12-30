package com.bank.management.dto;

public record LoginUserReq(
        String username,
        String password,
        String apiKey
) {}
