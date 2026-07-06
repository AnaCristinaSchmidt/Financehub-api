package com.financehub.api.dto;

import com.financehub.api.enums.TransactionStatus;
import com.financehub.api.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionResponse(
        Long id,
        Long accountId,
        Long destinationAccountId,
        Long categoryId,
        Long cardId,
        String description,
        BigDecimal amount,
        LocalDate occurredOn,
        TransactionType type,
        TransactionStatus status,
        String notes
) {
}
