package com.financehub.api.controller;

import com.financehub.api.dto.GoalRequest;
import com.financehub.api.dto.GoalResponse;
import com.financehub.api.security.UserPrincipal;
import com.financehub.api.service.GoalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/goals")
@RequiredArgsConstructor
public class GoalController {

    private final GoalService goalService;

    @GetMapping
    public List<GoalResponse> list(@AuthenticationPrincipal UserPrincipal principal) {
        return goalService.list(principal.user());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GoalResponse create(@AuthenticationPrincipal UserPrincipal principal, @Valid @RequestBody GoalRequest request) {
        return goalService.create(principal.user(), request);
    }

    @PutMapping("/{id}")
    public GoalResponse update(@AuthenticationPrincipal UserPrincipal principal, @PathVariable Long id, @Valid @RequestBody GoalRequest request) {
        return goalService.update(principal.user(), id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@AuthenticationPrincipal UserPrincipal principal, @PathVariable Long id) {
        goalService.delete(principal.user(), id);
    }
}
