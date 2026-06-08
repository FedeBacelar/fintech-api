package com.fede.fintech.application.usecase.account;

import com.fede.fintech.application.port.in.account.GetAllAccountsPort;
import com.fede.fintech.application.port.out.account.AccountRepositoryPort;
import com.fede.fintech.domain.model.Account;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllAccountsUseCase implements GetAllAccountsPort {

    private final AccountRepositoryPort accountRepository;

    @Override
    public List<Account> execute() {
        List<Account> accounts = accountRepository.findAll();

        return accounts;
    }
}
