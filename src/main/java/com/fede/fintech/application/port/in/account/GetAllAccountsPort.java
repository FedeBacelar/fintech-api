package com.fede.fintech.application.port.in.account;

import com.fede.fintech.domain.model.Account;

import java.util.List;

public interface GetAllAccountsPort {
    List<Account> execute();
}
