package com.financehub.api.controller;

import com.financehub.api.dto.AccountRequest;
import com.financehub.api.dto.AccountResponse;
import com.financehub.api.security.UserPrincipal;
import com.financehub.api.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @GetMapping
    public List<AccountResponse> list(@AuthenticationPrincipal UserPrincipal principal) {
        return accountService.list(principal.user());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse create(@AuthenticationPrincipal UserPrincipal principal, @Valid @RequestBody AccountRequest request) {
        return accountService.create(principal.user(), request);
    }

    @PutMapping("/{id}")
    public AccountResponse update(@AuthenticationPrincipal UserPrincipal principal, @PathVariable Long id, @Valid @RequestBody AccountRequest request) {
        return accountService.update(principal.user(), id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@AuthenticationPrincipal UserPrincipal principal, @PathVariable Long id) {
        accountService.delete(principal.user(), id);
    }
}
