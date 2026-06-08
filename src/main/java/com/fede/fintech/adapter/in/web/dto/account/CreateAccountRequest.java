package com.fede.fintech.adapter.in.web.dto.account;

import com.fede.fintech.domain.enums.Currency;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateAccountRequest(
        @Schema(example = "1")
        @NotNull
        Long userId,

        @Schema(example = "1000.00")
        @NotNull
        @DecimalMin(value = "0.00")
        BigDecimal initialBalance,

        @Schema(example = "ARS")
        @NotNull
        Currency currency
) {
}
