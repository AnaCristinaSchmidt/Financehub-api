package com.financehub.api.dto;

import com.financehub.api.enums.TransactionType;

import java.time.LocalDate;

public record TransactionFilter(
        TransactionType type,
        Long accountId,
        Long categoryId,
        LocalDate startDate,
        LocalDate endDate,
        String description
) {
}
