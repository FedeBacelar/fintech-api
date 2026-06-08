package com.fede.fintech.application.usecase.account;

import com.fede.fintech.application.port.out.account.AccountRepositoryPort;
import com.fede.fintech.application.port.out.user.UserRepositoryPort;
import com.fede.fintech.domain.enums.Currency;
import com.fede.fintech.domain.exception.UserNotFoundException;
import com.fede.fintech.domain.model.Account;
import com.fede.fintech.domain.model.User;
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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateAccountUseCaseTest {
    @Mock
    private AccountRepositoryPort accountRepository;
    @Mock
    private UserRepositoryPort userRepository;
    @InjectMocks
    private CreateAccountUseCase useCase;

    @Test
    void createsAccountForExistingUser() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(new User(1L, "Fede", "Perez", "fede@example.com", "1", LocalDateTime.now())));
        when(accountRepository.save(any(Account.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Account account = useCase.execute(1L, BigDecimal.TEN, Currency.ARS);

        assertEquals(1L, account.getUserId());
        assertEquals(Currency.ARS, account.getCurrency());
    }

    @Test
    void failsWhenUserDoesNotExist() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> useCase.execute(99L, BigDecimal.TEN, Currency.ARS));
        verify(accountRepository, never()).save(any());
    }
}
