package com.financehub.api.dto;

import com.financehub.api.enums.TransactionStatus;
import com.financehub.api.enums.TransactionType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionRequest(
        @NotNull Long accountId,
        Long destinationAccountId,
        Long categoryId,
        Long cardId,
        @NotBlank @Size(max = 140) String description,
        @NotNull @Positive BigDecimal amount,
        @NotNull LocalDate occurredOn,
        @NotNull TransactionType type,
        TransactionStatus status,
        @Size(max = 500) String notes,
        @Min(1) @Max(120) Integer installments
) {
}
