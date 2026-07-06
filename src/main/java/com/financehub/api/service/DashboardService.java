package com.financehub.api.service;

import com.financehub.api.dto.CategoryAmountResponse;
import com.financehub.api.dto.DashboardResponse;
import com.financehub.api.entity.User;
import com.financehub.api.enums.TransactionType;
import com.financehub.api.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.YearMonth;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final TransactionRepository transactionRepository;

    public DashboardResponse monthly(User user, YearMonth month) {
        var start = month.atDay(1);
        var end = month.atEndOfMonth();
        var income = transactionRepository.sumByTypeAndPeriod(user.getId(), TransactionType.INCOME, start, end);
        var expense = transactionRepository.sumByTypeAndPeriod(user.getId(), TransactionType.EXPENSE, start, end);
        var byCategory = transactionRepository.sumExpensesByCategory(user.getId(), start, end)
                .stream()
                .map(row -> new CategoryAmountResponse((String) row[0], (java.math.BigDecimal) row[1]))
                .toList();
        return new DashboardResponse(month, income, expense, income.subtract(expense), byCategory);
    }
}
