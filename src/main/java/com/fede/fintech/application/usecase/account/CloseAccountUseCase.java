package com.fede.fintech.application.usecase.account;

import com.fede.fintech.application.port.in.account.CloseAccountPort;
import com.fede.fintech.application.port.out.account.AccountRepositoryPort;
import com.fede.fintech.domain.exception.AccountNotFoundException;
import com.fede.fintech.domain.model.Account;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CloseAccountUseCase implements CloseAccountPort {

    private final AccountRepositoryPort accountRepository;

    @Override
    public Account execute(Long id) {

        Account account = accountRepository.findById(id).orElseThrow(() -> new AccountNotFoundException(id));

        account.close();

        return accountRepository.save(account);
    }
}
