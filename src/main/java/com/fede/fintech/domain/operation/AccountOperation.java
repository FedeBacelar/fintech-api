package com.fede.fintech.domain.operation;

import com.fede.fintech.domain.model.Account;

public interface AccountOperation {
    void apply(Account account);

}
