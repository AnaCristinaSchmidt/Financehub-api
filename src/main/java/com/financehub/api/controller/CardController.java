package com.financehub.api.controller;

import com.financehub.api.dto.CardRequest;
import com.financehub.api.dto.CardResponse;
import com.financehub.api.security.UserPrincipal;
import com.financehub.api.service.CardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cards")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    @GetMapping
    public List<CardResponse> list(@AuthenticationPrincipal UserPrincipal principal) {
        return cardService.list(principal.user());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CardResponse create(@AuthenticationPrincipal UserPrincipal principal, @Valid @RequestBody CardRequest request) {
        return cardService.create(principal.user(), request);
    }

    @PutMapping("/{id}")
    public CardResponse update(@AuthenticationPrincipal UserPrincipal principal, @PathVariable Long id, @Valid @RequestBody CardRequest request) {
        return cardService.update(principal.user(), id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@AuthenticationPrincipal UserPrincipal principal, @PathVariable Long id) {
        cardService.delete(principal.user(), id);
    }
}
