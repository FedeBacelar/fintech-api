package com.fede.fintech.application.usecase.account;

import com.fede.fintech.application.port.in.account.CreateAccountPort;
import com.fede.fintech.application.port.out.account.AccountRepositoryPort;
import com.fede.fintech.application.port.out.user.UserRepositoryPort;
import com.fede.fintech.domain.enums.Currency;
import com.fede.fintech.domain.exception.BusinessValidationException;
import com.fede.fintech.domain.exception.UserNotFoundException;
import com.fede.fintech.domain.model.Account;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CreateAccountUseCase implements CreateAccountPort {

    private final AccountRepositoryPort accountRepository;
    private final UserRepositoryPort userRepository;

    @Override
    public Account execute(Long userId, BigDecimal initialBalance, Currency currency) {

        if (initialBalance == null || initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new BusinessValidationException("Initial balance cannot be negative");
        }

        userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException(userId));

        return accountRepository.save(Account.create(userId, initialBalance, currency));
    }
}
