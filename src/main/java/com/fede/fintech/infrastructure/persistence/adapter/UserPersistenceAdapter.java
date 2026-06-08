package com.fede.fintech.infrastructure.persistence.adapter;

import com.fede.fintech.application.port.out.user.UserRepositoryPort;
import com.fede.fintech.domain.model.User;
import com.fede.fintech.infrastructure.persistence.mapper.UserPersistenceMapper;
import com.fede.fintech.infrastructure.persistence.repository.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserPersistenceAdapter implements UserRepositoryPort {

    private final UserJpaRepository repository;

    public User save(User user) {
        return UserPersistenceMapper.toDomain(repository.save(UserPersistenceMapper.toEntity(user)));
    }

    public List<User> findAll() {
        return repository.findAll().stream()
                .map(userEntity -> UserPersistenceMapper.toDomain(userEntity))
                .toList();
    }

    public Optional<User> findById(Long id) {
        return repository.findById(id)
                .map(userEntity -> UserPersistenceMapper.toDomain(userEntity));
    }

    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    public boolean existsByDocumentNumber(String documentNumber) {
        return repository.existsByDocumentNumber(documentNumber);
    }
}
