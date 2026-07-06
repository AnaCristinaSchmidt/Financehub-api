package com.financehub.api.service;

import com.financehub.api.dto.PasswordChangeRequest;
import com.financehub.api.dto.UserResponse;
import com.financehub.api.dto.UserUpdateRequest;
import com.financehub.api.entity.User;
import com.financehub.api.exception.BusinessException;
import com.financehub.api.mapper.UserMapper;
import com.financehub.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponse profile(User user) {
        return UserMapper.toResponse(user);
    }

    @Transactional
    public UserResponse update(User user, UserUpdateRequest request) {
        user.setName(request.name());
        return UserMapper.toResponse(userRepository.save(user));
    }

    @Transactional
    public void changePassword(User user, PasswordChangeRequest request) {
        if (!passwordEncoder.matches(request.currentPassword(), user.getPassword())) {
            throw new BusinessException("Current password does not match");
        }
        user.setPassword(passwordEncoder.encode(request.newPassword()));
        userRepository.save(user);
    }

    @Transactional
    public void deactivate(User user) {
        user.setActive(false);
        userRepository.save(user);
    }
}
