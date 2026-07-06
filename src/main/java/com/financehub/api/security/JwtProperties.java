package com.financehub.api.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "financehub.security")
public record JwtProperties(
        String jwtSecret,
        long accessTokenMinutes,
        long refreshTokenDays
) {
}
