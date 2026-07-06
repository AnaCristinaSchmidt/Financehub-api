package com.financehub.api.mapper;

import com.financehub.api.dto.*;
import com.financehub.api.entity.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class FinanceMapper {

    private FinanceMapper() {
    }

    public static AccountResponse toResponse(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getName(),
                account.getInstitution(),
                account.getType(),
                account.getInitialBalance(),
                account.isActive()
        );
    }

    public static CardResponse toResponse(Card card) {
        return new CardResponse(
                card.getId(),
                card.getAccount().getId(),
                card.getName(),
                card.getBrand(),
                card.getLimitAmount(),
                card.getClosingDay(),
                card.getDueDay(),
                card.isActive()
        );
    }

    public static CategoryResponse toResponse(Category category) {
        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getType(),
                category.getColor(),
                category.isActive()
        );
    }

    public static TransactionResponse toResponse(Transaction transaction) {
        return new TransactionResponse(
                transaction.getId(),
                transaction.getAccount().getId(),
                transaction.getDestinationAccount() == null ? null : transaction.getDestinationAccount().getId(),
                transaction.getCategory() == null ? null : transaction.getCategory().getId(),
                transaction.getCard() == null ? null : transaction.getCard().getId(),
                transaction.getDescription(),
                transaction.getAmount(),
                transaction.getOccurredOn(),
                transaction.getType(),
                transaction.getStatus(),
                transaction.getNotes()
        );
    }

    public static GoalResponse toResponse(Goal goal) {
        var progress = BigDecimal.ZERO;
        if (goal.getTargetAmount().compareTo(BigDecimal.ZERO) > 0) {
            progress = goal.getCurrentAmount()
                    .multiply(BigDecimal.valueOf(100))
                    .divide(goal.getTargetAmount(), 2, RoundingMode.HALF_UP);
        }
        return new GoalResponse(
                goal.getId(),
                goal.getName(),
                goal.getTargetAmount(),
                goal.getCurrentAmount(),
                goal.getDeadline(),
                goal.isAchieved(),
                progress
        );
    }

    public static BudgetResponse toResponse(Budget budget) {
        return new BudgetResponse(
                budget.getId(),
                budget.getCategory().getId(),
                budget.getLimitAmount(),
                budget.getMonth()
        );
    }
}
