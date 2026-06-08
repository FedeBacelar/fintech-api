package com.fede.fintech.application.usecase.account;

import com.fede.fintech.application.port.out.account.AccountRepositoryPort;
import com.fede.fintech.domain.enums.AccountStatus;
import com.fede.fintech.domain.enums.Currency;
import com.fede.fintech.domain.exception.AccountNotFoundException;
import com.fede.fintech.domain.model.Account;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetAccountByIdUseCaseTest {

    @Mock
    private AccountRepositoryPort accountRepository;

    @InjectMocks
    private GetAccountByIdUseCase useCase;

    @Test
    void getsAccountById() {
        Account account = account();
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));

        Account result = useCase.execute(1L);

        assertEquals(1L, result.getId());
        assertEquals("ACC-1", result.getAccountNumber());
    }

    @Test
    void failsWhenAccountDoesNotExist() {
        when(accountRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(AccountNotFoundException.class, () -> useCase.execute(99L));
    }

    private Account account() {
        LocalDateTime now = LocalDateTime.now();
        return new Account(1L, "ACC-1", BigDecimal.TEN, Currency.ARS, AccountStatus.ACTIVE, 1L, now, now);
    }
}
