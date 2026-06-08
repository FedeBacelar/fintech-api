package com.fede.fintech.application.usecase.account;

import com.fede.fintech.application.port.in.account.GetAccountByIdPort;
import com.fede.fintech.application.port.out.account.AccountRepositoryPort;
import com.fede.fintech.domain.exception.AccountNotFoundException;
import com.fede.fintech.domain.model.Account;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetAccountByIdUseCase implements GetAccountByIdPort {

    private final AccountRepositoryPort accountRepository;

    @Override
    public Account execute(Long id) {
        Optional<Account> account = accountRepository.findById(id);

        return account.orElseThrow(() -> new AccountNotFoundException(id));
    }
}
