package com.financehub.api.controller;

import com.financehub.api.dto.PasswordChangeRequest;
import com.financehub.api.dto.UserResponse;
import com.financehub.api.dto.UserUpdateRequest;
import com.financehub.api.security.UserPrincipal;
import com.financehub.api.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users/me")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public UserResponse profile(@AuthenticationPrincipal UserPrincipal principal) {
        return userService.profile(principal.user());
    }

    @PutMapping
    public UserResponse update(@AuthenticationPrincipal UserPrincipal principal, @Valid @RequestBody UserUpdateRequest request) {
        return userService.update(principal.user(), request);
    }

    @PatchMapping("/password")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void changePassword(@AuthenticationPrincipal UserPrincipal principal, @Valid @RequestBody PasswordChangeRequest request) {
        userService.changePassword(principal.user(), request);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deactivate(@AuthenticationPrincipal UserPrincipal principal) {
        userService.deactivate(principal.user());
    }
}
