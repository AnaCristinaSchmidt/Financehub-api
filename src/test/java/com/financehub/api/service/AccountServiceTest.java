package com.financehub.api.service;

import com.financehub.api.dto.AccountRequest;
import com.financehub.api.entity.Account;
import com.financehub.api.entity.User;
import com.financehub.api.enums.AccountType;
import com.financehub.api.exception.ResourceNotFoundException;
import com.financehub.api.repository.AccountRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private AccountService accountService;

    @Test
    void shouldCreateAccountForAuthenticatedUser() {
        var user = User.builder().id(1L).name("Ana").email("ana@mail.com").active(true).build();
        var request = new AccountRequest("Nubank", "Nubank", AccountType.CHECKING, BigDecimal.TEN);
        when(accountRepository.save(any(Account.class))).thenAnswer(invocation -> {
            Account account = invocation.getArgument(0);
            account.setId(10L);
            return account;
        });

        var response = accountService.create(user, request);

        assertThat(response.id()).isEqualTo(10L);
        assertThat(response.name()).isEqualTo("Nubank");
        assertThat(response.active()).isTrue();
        verify(accountRepository).save(any(Account.class));
    }

    @Test
    void shouldThrowWhenAccountDoesNotBelongToUser() {
        var user = User.builder().id(1L).build();
        when(accountRepository.findByIdAndUserId(99L, 1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> accountService.getOwned(99L, user))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
