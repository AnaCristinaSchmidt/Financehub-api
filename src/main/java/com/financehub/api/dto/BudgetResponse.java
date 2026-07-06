package com.financehub.api.dto;

import java.math.BigDecimal;

public record BudgetResponse(Long id, Long categoryId, BigDecimal limitAmount, String month) {
}
