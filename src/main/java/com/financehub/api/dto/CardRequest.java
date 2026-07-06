package com.financehub.api.dto;

import com.financehub.api.enums.CardBrand;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CardRequest(
        @NotNull Long accountId,
        @NotBlank @Size(max = 100) String name,
        @NotNull CardBrand brand,
        @NotNull @PositiveOrZero BigDecimal limitAmount,
        @NotNull @Min(1) @Max(31) Integer closingDay,
        @NotNull @Min(1) @Max(31) Integer dueDay
) {
}
