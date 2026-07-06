package com.financehub.api.dto;

import com.financehub.api.enums.CardBrand;

import java.math.BigDecimal;

public record CardResponse(
        Long id,
        Long accountId,
        String name,
        CardBrand brand,
        BigDecimal limitAmount,
        Integer closingDay,
        Integer dueDay,
        boolean active
) {
}
