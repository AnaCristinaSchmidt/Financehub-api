package com.financehub.api.controller;

import com.financehub.api.dto.BudgetRequest;
import com.financehub.api.dto.BudgetResponse;
import com.financehub.api.security.UserPrincipal;
import com.financehub.api.service.BudgetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/budgets")
@RequiredArgsConstructor
public class BudgetController {

    private final BudgetService budgetService;

    @GetMapping
    public List<BudgetResponse> list(@AuthenticationPrincipal UserPrincipal principal, @RequestParam String month) {
        return budgetService.list(principal.user(), month);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BudgetResponse create(@AuthenticationPrincipal UserPrincipal principal, @Valid @RequestBody BudgetRequest request) {
        return budgetService.create(principal.user(), request);
    }

    @PutMapping("/{id}")
    public BudgetResponse update(@AuthenticationPrincipal UserPrincipal principal, @PathVariable Long id, @Valid @RequestBody BudgetRequest request) {
        return budgetService.update(principal.user(), id, request);
    }
}
