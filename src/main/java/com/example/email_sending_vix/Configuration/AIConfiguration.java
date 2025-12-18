package com.example.email_sending_vix.Configuration;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;


@Getter
@Setter
@ConfigurationProperties(prefix = "spring.ai.gemini")
public class AIConfiguration {
    private String apiKey;
    private String baseUrl;
}
