package com.fede.fintech.application.port.in.user;

import com.fede.fintech.domain.model.User;

public interface CreateUserPort {
    User execute(String firstName, String lastName, String email, String documentNumber);
}
