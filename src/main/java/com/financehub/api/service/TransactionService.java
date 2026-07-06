package com.financehub.api.service;

import com.financehub.api.dto.TransactionFilter;
import com.financehub.api.dto.TransactionRequest;
import com.financehub.api.dto.TransactionResponse;
import com.financehub.api.entity.Installment;
import com.financehub.api.entity.Transaction;
import com.financehub.api.entity.User;
import com.financehub.api.enums.TransactionStatus;
import com.financehub.api.enums.TransactionType;
import com.financehub.api.exception.BusinessException;
import com.financehub.api.exception.ResourceNotFoundException;
import com.financehub.api.mapper.FinanceMapper;
import com.financehub.api.repository.CardRepository;
import com.financehub.api.repository.InstallmentRepository;
import com.financehub.api.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.RoundingMode;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final InstallmentRepository installmentRepository;
    private final AccountService accountService;
    private final CategoryService categoryService;
    private final CardRepository cardRepository;

    public Page<TransactionResponse> search(User user, TransactionFilter filter, Pageable pageable) {
        return transactionRepository.findAll(TransactionSpecifications.byFilter(user.getId(), filter), pageable)
                .map(FinanceMapper::toResponse);
    }

    public TransactionResponse get(User user, Long id) {
        return FinanceMapper.toResponse(getOwned(id, user));
    }

    @Transactional
    public TransactionResponse create(User user, TransactionRequest request) {
        validateTransfer(request);
        var transaction = buildTransaction(user, request, new Transaction());
        var saved = transactionRepository.save(transaction);
        createInstallmentsIfNeeded(request, saved);
        return FinanceMapper.toResponse(saved);
    }

    @Transactional
    public TransactionResponse update(User user, Long id, TransactionRequest request) {
        validateTransfer(request);
        var transaction = getOwned(id, user);
        return FinanceMapper.toResponse(transactionRepository.save(buildTransaction(user, request, transaction)));
    }

    @Transactional
    public void delete(User user, Long id) {
        transactionRepository.delete(getOwned(id, user));
    }

    public Transaction getOwned(Long id, User user) {
        return transactionRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Transaction", id));
    }

    private Transaction buildTransaction(User user, TransactionRequest request, Transaction transaction) {
        transaction.setUser(user);
        transaction.setAccount(accountService.getOwned(request.accountId(), user));
        transaction.setDestinationAccount(request.destinationAccountId() == null ? null : accountService.getOwned(request.destinationAccountId(), user));
        transaction.setCategory(request.categoryId() == null ? null : categoryService.getOwned(request.categoryId(), user));
        transaction.setCard(request.cardId() == null ? null : cardRepository.findByIdAndUserId(request.cardId(), user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Card", request.cardId())));
        transaction.setDescription(request.description());
        transaction.setAmount(request.amount());
        transaction.setOccurredOn(request.occurredOn());
        transaction.setType(request.type());
        transaction.setStatus(request.status() == null ? TransactionStatus.PAID : request.status());
        transaction.setNotes(request.notes());
        return transaction;
    }

    private void validateTransfer(TransactionRequest request) {
        if (request.type() == TransactionType.TRANSFER && request.destinationAccountId() == null) {
            throw new BusinessException("Destination account is required for transfers");
        }
    }

    private void createInstallmentsIfNeeded(TransactionRequest request, Transaction transaction) {
        if (request.installments() == null || request.installments() <= 1) {
            return;
        }
        var amount = request.amount().divide(java.math.BigDecimal.valueOf(request.installments()), 2, RoundingMode.HALF_UP);
        for (int i = 1; i <= request.installments(); i++) {
            installmentRepository.save(Installment.builder()
                    .transaction(transaction)
                    .number(i)
                    .total(request.installments())
                    .amount(amount)
                    .dueDate(request.occurredOn().plusMonths(i - 1L))
                    .paid(false)
                    .build());
        }
    }
}
