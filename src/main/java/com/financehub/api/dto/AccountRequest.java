package com.financehub.api.dto;

import com.financehub.api.enums.AccountType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record AccountRequest(
        @NotBlank @Size(max = 100) String name,
        @Size(max = 80) String institution,
        @NotNull AccountType type,
        @NotNull @PositiveOrZero BigDecimal initialBalance
) {
}
