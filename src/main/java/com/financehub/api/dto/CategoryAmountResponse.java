package com.financehub.api.dto;

import java.math.BigDecimal;

public record CategoryAmountResponse(String category, BigDecimal amount) {
}
