package com.fede.fintech.infrastructure.persistence.adapter;

import com.fede.fintech.application.port.out.account.AccountRepositoryPort;
import com.fede.fintech.domain.model.Account;
import com.fede.fintech.infrastructure.persistence.mapper.AccountPersistenceMapper;
import com.fede.fintech.infrastructure.persistence.repository.AccountJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AccountPersistenceAdapter implements AccountRepositoryPort {

    private final AccountJpaRepository repository;

    public Account save(Account account) {
        return AccountPersistenceMapper.toDomain(repository.save(AccountPersistenceMapper.toEntity(account)));
    }

    public List<Account> findAll() {
        return repository.findAll().stream()
                .map(accountEntity -> AccountPersistenceMapper.toDomain(accountEntity))
                .toList();
    }

    public Optional<Account> findById(Long id) {
        return repository.findById(id)
                .map(accountEntity -> AccountPersistenceMapper.toDomain(accountEntity));
    }
}
