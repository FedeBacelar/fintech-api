package com.fede.fintech.adapter.in.web.dto.user;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CreateUserRequest(
        @Schema(example = "Federico")
        @NotBlank
        String firstName,

        @Schema(example = "Bacelar")
        @NotBlank
        String lastName,

        @Schema(example = "fedebacelar@gmail.com")
        @NotBlank @Email
        String email,

        @Schema(example = "43583020")
        @NotBlank
        String documentNumber
) {
}
