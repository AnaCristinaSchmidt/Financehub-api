package com.financehub.api.controller;

import com.financehub.api.dto.TransactionFilter;
import com.financehub.api.dto.TransactionRequest;
import com.financehub.api.dto.TransactionResponse;
import com.financehub.api.enums.TransactionType;
import com.financehub.api.security.UserPrincipal;
import com.financehub.api.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping
    public Page<TransactionResponse> search(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestParam(required = false) TransactionType type,
            @RequestParam(required = false) Long accountId,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) String description,
            Pageable pageable
    ) {
        var filter = new TransactionFilter(type, accountId, categoryId, startDate, endDate, description);
        return transactionService.search(principal.user(), filter, pageable);
    }

    @GetMapping("/{id}")
    public TransactionResponse get(@AuthenticationPrincipal UserPrincipal principal, @PathVariable Long id) {
        return transactionService.get(principal.user(), id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponse create(@AuthenticationPrincipal UserPrincipal principal, @Valid @RequestBody TransactionRequest request) {
        return transactionService.create(principal.user(), request);
    }

    @PutMapping("/{id}")
    public TransactionResponse update(@AuthenticationPrincipal UserPrincipal principal, @PathVariable Long id, @Valid @RequestBody TransactionRequest request) {
        return transactionService.update(principal.user(), id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@AuthenticationPrincipal UserPrincipal principal, @PathVariable Long id) {
        transactionService.delete(principal.user(), id);
    }
}
