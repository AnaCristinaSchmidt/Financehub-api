package com.financehub.api.service;

import com.financehub.api.dto.AccountRequest;
import com.financehub.api.dto.AccountResponse;
import com.financehub.api.entity.Account;
import com.financehub.api.entity.User;
import com.financehub.api.exception.ResourceNotFoundException;
import com.financehub.api.mapper.FinanceMapper;
import com.financehub.api.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;

    public List<AccountResponse> list(User user) {
        return accountRepository.findByUserIdAndActiveTrue(user.getId()).stream().map(FinanceMapper::toResponse).toList();
    }

    public Account getOwned(Long id, User user) {
        return accountRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Account", id));
    }

    @Transactional
    public AccountResponse create(User user, AccountRequest request) {
        var account = Account.builder()
                .user(user)
                .name(request.name())
                .institution(request.institution())
                .type(request.type())
                .initialBalance(request.initialBalance())
                .active(true)
                .build();
        return FinanceMapper.toResponse(accountRepository.save(account));
    }

    @Transactional
    public AccountResponse update(User user, Long id, AccountRequest request) {
        var account = getOwned(id, user);
        account.setName(request.name());
        account.setInstitution(request.institution());
        account.setType(request.type());
        account.setInitialBalance(request.initialBalance());
        return FinanceMapper.toResponse(accountRepository.save(account));
    }

    @Transactional
    public void delete(User user, Long id) {
        var account = getOwned(id, user);
        account.setActive(false);
        accountRepository.save(account);
    }
}
