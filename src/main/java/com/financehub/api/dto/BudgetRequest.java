package com.financehub.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record BudgetRequest(
        @NotNull Long categoryId,
        @NotNull @PositiveOrZero BigDecimal limitAmount,
        @NotBlank @Pattern(regexp = "\\d{4}-\\d{2}") String month
) {
}
