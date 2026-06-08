package com.fede.fintech.infrastructure.external.dolarapi;

import com.fede.fintech.application.port.out.exchangerate.ExchangeRateProviderPort;
import com.fede.fintech.domain.exception.ExternalExchangeRateException;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;

@Component
@EnableConfigurationProperties(DolarApiProperties.class)
public class DolarApiExchangeRateAdapter implements ExchangeRateProviderPort {

    private final RestClient restClient;

    public DolarApiExchangeRateAdapter(DolarApiProperties properties, RestClient.Builder builder) {
        this.restClient = builder.baseUrl(properties.getBaseUrl()).build();
    }

    public BigDecimal getDollarMepBuyRate() {
        try {
            DolarApiRateResponse response = restClient.get()
                    .uri("/v1/dolares/bolsa")
                    .retrieve()
                    .body(DolarApiRateResponse.class);
            if (response == null || response.compra() == null) {
                throw new ExternalExchangeRateException("Dollar MEP buy rate is not available");
            }
            return response.compra();
        } catch (ExternalExchangeRateException exception) {
            throw exception;
        } catch (RuntimeException exception) {
            throw new ExternalExchangeRateException("Could not fetch Dollar MEP rate");
        }
    }

    private record DolarApiRateResponse(BigDecimal compra) {
    }
}
