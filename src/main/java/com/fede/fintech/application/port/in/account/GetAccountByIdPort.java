package com.fede.fintech.application.port.in.account;

import com.fede.fintech.domain.model.Account;

public interface GetAccountByIdPort {
    Account execute(Long id);
}
