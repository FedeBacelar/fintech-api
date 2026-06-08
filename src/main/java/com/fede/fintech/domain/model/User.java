package com.fede.fintech.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class User {

    private Long id;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String documentNumber;
    private final LocalDateTime createdAt;

    public static User create(String firstName, String lastName, String email, String documentNumber) {
        return new User(null, firstName, lastName, email, documentNumber, LocalDateTime.now());
    }
}
