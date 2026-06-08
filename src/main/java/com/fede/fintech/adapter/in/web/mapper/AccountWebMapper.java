package com.fede.fintech.adapter.in.web.mapper;

import com.fede.fintech.adapter.in.web.dto.account.AccountResponse;
import com.fede.fintech.domain.model.Account;

public class AccountWebMapper {

    public static AccountResponse toResponse(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getBalance(),
                account.getCurrency(),
                account.getStatus(),
                account.getUserId(),
                account.getCreatedAt(),
                account.getUpdatedAt()
        );
    }
}
