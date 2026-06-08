package com.fede.fintech.application.port.out.user;

import com.fede.fintech.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepositoryPort {
    User save(User user);
    List<User> findAll();
    Optional<User> findById(Long id);
    boolean existsByEmail(String email);
    boolean existsByDocumentNumber(String documentNumber);
}
