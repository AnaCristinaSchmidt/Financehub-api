package com.financehub.api.service;

import com.financehub.api.dto.CardRequest;
import com.financehub.api.dto.CardResponse;
import com.financehub.api.entity.Card;
import com.financehub.api.entity.User;
import com.financehub.api.exception.ResourceNotFoundException;
import com.financehub.api.mapper.FinanceMapper;
import com.financehub.api.repository.CardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository cardRepository;
    private final AccountService accountService;

    public List<CardResponse> list(User user) {
        return cardRepository.findByUserIdAndActiveTrue(user.getId()).stream().map(FinanceMapper::toResponse).toList();
    }

    public Card getOwned(Long id, User user) {
        return cardRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Card", id));
    }

    @Transactional
    public CardResponse create(User user, CardRequest request) {
        var card = Card.builder()
                .user(user)
                .account(accountService.getOwned(request.accountId(), user))
                .name(request.name())
                .brand(request.brand())
                .limitAmount(request.limitAmount())
                .closingDay(request.closingDay())
                .dueDay(request.dueDay())
                .active(true)
                .build();
        return FinanceMapper.toResponse(cardRepository.save(card));
    }

    @Transactional
    public CardResponse update(User user, Long id, CardRequest request) {
        var card = getOwned(id, user);
        card.setAccount(accountService.getOwned(request.accountId(), user));
        card.setName(request.name());
        card.setBrand(request.brand());
        card.setLimitAmount(request.limitAmount());
        card.setClosingDay(request.closingDay());
        card.setDueDay(request.dueDay());
        return FinanceMapper.toResponse(cardRepository.save(card));
    }

    @Transactional
    public void delete(User user, Long id) {
        var card = getOwned(id, user);
        card.setActive(false);
        cardRepository.save(card);
    }
}
