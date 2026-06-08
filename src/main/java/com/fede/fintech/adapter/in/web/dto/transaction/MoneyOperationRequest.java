package com.fede.fintech.adapter.in.web.dto.transaction;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record MoneyOperationRequest(
        @Schema(example = "500.00")
        @NotNull @DecimalMin(value = "0.01")
        BigDecimal amount
) {
}
