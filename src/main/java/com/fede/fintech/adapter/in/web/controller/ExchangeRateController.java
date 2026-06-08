package com.fede.fintech.adapter.in.web.controller;

import com.fede.fintech.adapter.in.web.dto.exchangerate.ExchangeRateResponse;
import com.fede.fintech.application.port.in.exchangerate.GetDollarMepRatePort;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/exchange-rates")
@RequiredArgsConstructor
public class ExchangeRateController {

    private final GetDollarMepRatePort getDollarMepRatePort;

    @GetMapping("/dollar-mep")
    @Operation(summary = "Get Dollar MEP buy rate")
    public ExchangeRateResponse dollarMep() {
        String rateName = "DOLLAR_MEP";

        BigDecimal buyRate = getDollarMepRatePort.execute();

        return new ExchangeRateResponse(rateName, buyRate);
    }
}
