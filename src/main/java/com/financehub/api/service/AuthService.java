package com.financehub.api.service;

import com.financehub.api.dto.*;
import com.financehub.api.entity.RefreshToken;
import com.financehub.api.entity.Role;
import com.financehub.api.entity.User;
import com.financehub.api.enums.RoleName;
import com.financehub.api.exception.BusinessException;
import com.financehub.api.mapper.UserMapper;
import com.financehub.api.repository.RefreshTokenRepository;
import com.financehub.api.repository.RoleRepository;
import com.financehub.api.repository.UserRepository;
import com.financehub.api.security.JwtProperties;
import com.financehub.api.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final JwtProperties jwtProperties;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new BusinessException("Email already registered");
        }
        var role = roleRepository.findByName(RoleName.ROLE_USER)
                .orElseGet(() -> roleRepository.save(Role.builder().name(RoleName.ROLE_USER).build()));
        var user = User.builder()
                .name(request.name())
                .email(request.email().toLowerCase())
                .password(passwordEncoder.encode(request.password()))
                .active(true)
                .roles(Set.of(role))
                .build();
        return issueTokens(userRepository.save(user));
    }

    @Transactional
    public AuthResponse login(AuthRequest request) {
        var email = request.email().toLowerCase();
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, request.password())
        );
        var user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException("Invalid credentials"));
        return issueTokens(user);
    }

    @Transactional
    public AuthResponse refresh(RefreshTokenRequest request) {
        var refreshToken = refreshTokenRepository.findByToken(request.refreshToken())
                .orElseThrow(() -> new BusinessException("Invalid refresh token"));
        if (refreshToken.isRevoked() || refreshToken.getExpiresAt().isBefore(OffsetDateTime.now())) {
            throw new BusinessException("Expired refresh token");
        }
        refreshToken.setRevoked(true);
        return issueTokens(refreshToken.getUser());
    }

    private AuthResponse issueTokens(User user) {
        var refreshToken = RefreshToken.builder()
                .user(user)
                .token(UUID.randomUUID().toString())
                .expiresAt(OffsetDateTime.now().plusDays(jwtProperties.refreshTokenDays()))
                .revoked(false)
                .build();
        refreshTokenRepository.save(refreshToken);
        return new AuthResponse("Bearer", jwtService.generateAccessToken(user), refreshToken.getToken(), UserMapper.toResponse(user));
    }
}
