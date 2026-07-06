package com.financehub.api.dto;

import java.util.Set;

public record UserResponse(Long id, String name, String email, boolean active, Set<String> roles) {
}
