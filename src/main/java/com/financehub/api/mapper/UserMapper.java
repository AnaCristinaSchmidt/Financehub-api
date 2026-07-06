package com.financehub.api.mapper;

import com.financehub.api.dto.UserResponse;
import com.financehub.api.entity.User;

import java.util.stream.Collectors;

public final class UserMapper {

    private UserMapper() {
    }

    public static UserResponse toResponse(User user) {
        var roles = user.getRoles()
                .stream()
                .map(role -> role.getName().name())
                .collect(Collectors.toSet());
        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.isActive(), roles);
    }
}
