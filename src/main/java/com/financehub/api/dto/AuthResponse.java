package com.financehub.api.dto;

public record AuthResponse(
        String tokenType,
        String accessToken,
        String refreshToken,
        UserResponse user
) {
}
