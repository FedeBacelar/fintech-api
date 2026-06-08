package com.fede.fintech.infrastructure.persistence.repository;

import com.fede.fintech.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserJpaRepository extends JpaRepository<UserEntity, Long> {
    boolean existsByEmail(String email);
    boolean existsByDocumentNumber(String documentNumber);
}
