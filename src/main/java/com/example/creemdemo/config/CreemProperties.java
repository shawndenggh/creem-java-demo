package com.example.creemdemo.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties("creem")
public class CreemProperties {

    private String apiKey;

    private String signatureSecret;
}
