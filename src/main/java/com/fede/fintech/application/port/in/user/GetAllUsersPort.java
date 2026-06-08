package com.fede.fintech.application.port.in.user;

import com.fede.fintech.domain.model.User;

import java.util.List;

public interface GetAllUsersPort {
    List<User> execute();
}
