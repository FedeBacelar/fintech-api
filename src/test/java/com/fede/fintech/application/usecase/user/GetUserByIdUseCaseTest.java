package com.fede.fintech.application.usecase.user;

import com.fede.fintech.application.port.out.user.UserRepositoryPort;
import com.fede.fintech.domain.exception.UserNotFoundException;
import com.fede.fintech.domain.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetUserByIdUseCaseTest {

    @Mock
    private UserRepositoryPort userRepository;

    @InjectMocks
    private GetUserByIdUseCase useCase;

    @Test
    void getsUserById() {
        User user = new User(1L, "Fede", "Perez", "fede@example.com", "30111222", LocalDateTime.now());
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        User result = useCase.execute(1L);

        assertEquals(1L, result.getId());
        assertEquals("fede@example.com", result.getEmail());
    }

    @Test
    void failsWhenUserDoesNotExist() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> useCase.execute(99L));
    }
}
