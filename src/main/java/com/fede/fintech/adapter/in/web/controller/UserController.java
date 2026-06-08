package com.fede.fintech.adapter.in.web.controller;

import com.fede.fintech.adapter.in.web.dto.user.CreateUserRequest;
import com.fede.fintech.adapter.in.web.dto.user.UserResponse;
import com.fede.fintech.adapter.in.web.mapper.UserWebMapper;
import com.fede.fintech.application.port.in.user.CreateUserPort;
import com.fede.fintech.application.port.in.user.GetAllUsersPort;
import com.fede.fintech.application.port.in.user.GetUserByIdPort;
import com.fede.fintech.domain.model.User;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final CreateUserPort createUserPort;
    private final GetAllUsersPort getAllUsersPort;
    private final GetUserByIdPort getUserByIdPort;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create user")
    public UserResponse create(@Valid @RequestBody CreateUserRequest request) {

        String firstName = request.firstName();
        String lastName = request.lastName();
        String email = request.email();
        String documentNumber = request.documentNumber();

        User createdUser = createUserPort.execute(firstName, lastName, email, documentNumber);

        return UserWebMapper.toResponse(createdUser);
    }

    @GetMapping
    @Operation(summary = "List users")
    public List<UserResponse> findAll() {

        List<User> users = getAllUsersPort.execute();

        return users.stream()
                .map(user -> UserWebMapper.toResponse(user))
                .toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get user by id")
    public UserResponse findById(@PathVariable("id") Long userId) {
        User user = getUserByIdPort.execute(userId);

        return UserWebMapper.toResponse(user);
    }
}
