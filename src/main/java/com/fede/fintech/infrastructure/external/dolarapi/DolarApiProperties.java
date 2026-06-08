package com.fede.fintech.infrastructure.external.dolarapi;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "external.dolar-api")
public class DolarApiProperties {
    private String baseUrl;
}
