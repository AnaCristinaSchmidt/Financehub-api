package com.financehub.api.dto;

import com.financehub.api.enums.CategoryType;

public record CategoryResponse(Long id, String name, CategoryType type, String color, boolean active) {
}
