package com.financehub.api.service;

import com.financehub.api.dto.BudgetRequest;
import com.financehub.api.dto.BudgetResponse;
import com.financehub.api.entity.Budget;
import com.financehub.api.entity.User;
import com.financehub.api.exception.ResourceNotFoundException;
import com.financehub.api.mapper.FinanceMapper;
import com.financehub.api.repository.BudgetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BudgetService {

    private final BudgetRepository budgetRepository;
    private final CategoryService categoryService;

    public List<BudgetResponse> list(User user, String month) {
        return budgetRepository.findByUserIdAndMonth(user.getId(), month).stream().map(FinanceMapper::toResponse).toList();
    }

    @Transactional
    public BudgetResponse create(User user, BudgetRequest request) {
        var budget = Budget.builder()
                .user(user)
                .category(categoryService.getOwned(request.categoryId(), user))
                .limitAmount(request.limitAmount())
                .month(request.month())
                .build();
        return FinanceMapper.toResponse(budgetRepository.save(budget));
    }

    @Transactional
    public BudgetResponse update(User user, Long id, BudgetRequest request) {
        var budget = budgetRepository.findByIdAndUserId(id, user.getId()).orElseThrow(() -> new ResourceNotFoundException("Budget", id));
        budget.setCategory(categoryService.getOwned(request.categoryId(), user));
        budget.setLimitAmount(request.limitAmount());
        budget.setMonth(request.month());
        return FinanceMapper.toResponse(budgetRepository.save(budget));
    }
}
