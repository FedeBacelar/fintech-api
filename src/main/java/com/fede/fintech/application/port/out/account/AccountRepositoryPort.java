package com.fede.fintech.application.port.out.account;

import com.fede.fintech.domain.model.Account;

import java.util.List;
import java.util.Optional;

public interface AccountRepositoryPort {
    Account save(Account account);
    List<Account> findAll();
    Optional<Account> findById(Long id);
}
