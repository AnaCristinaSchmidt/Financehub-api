package com.financehub.api.dto;

import com.financehub.api.enums.AccountType;

import java.math.BigDecimal;

public record AccountResponse(
        Long id,
        String name,
        String institution,
        AccountType type,
        BigDecimal initialBalance,
        boolean active
) {
}
