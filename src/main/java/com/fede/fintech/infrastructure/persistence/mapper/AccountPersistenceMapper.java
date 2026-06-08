package com.fede.fintech.infrastructure.persistence.mapper;

import com.fede.fintech.domain.model.Account;
import com.fede.fintech.infrastructure.persistence.entity.AccountEntity;

public class AccountPersistenceMapper {
    public static Account toDomain(AccountEntity entity) {
        return new Account(
                entity.getId(),
                entity.getAccountNumber(),
                entity.getBalance(),
                entity.getCurrency(),
                entity.getStatus(),
                entity.getUserId(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public static AccountEntity toEntity(Account account) {
        AccountEntity entity = new AccountEntity();
        entity.setId(account.getId());
        entity.setAccountNumber(account.getAccountNumber());
        entity.setBalance(account.getBalance());
        entity.setCurrency(account.getCurrency());
        entity.setStatus(account.getStatus());
        entity.setUserId(account.getUserId());
        entity.setCreatedAt(account.getCreatedAt());
        entity.setUpdatedAt(account.getUpdatedAt());
        return entity;
    }
}
