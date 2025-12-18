package com.example.email_sending_vix.Service;

import com.example.email_sending_vix.Configuration.AIConfiguration;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.stereotype.Service;

@Service
public class GenerateMailTextServiceImp implements GenerateMailTextService {

    private final AIConfiguration aiConfiguration;

    public GenerateMailTextServiceImp(AIConfiguration aiConfiguration) {
        this.aiConfiguration = aiConfiguration;
    }

    @Override
    public String generateMailText(String prompt , String template) {
        if (aiConfiguration.getApiKey() == null || aiConfiguration.getApiKey().trim().isEmpty()) {
            throw new IllegalStateException("API Key não configurada. Verifique a variável de ambiente GOOGLE_API_KEY e a propriedade spring.ai.gemini.api-key");
        }

        Client client = Client.builder()
                .apiKey(aiConfiguration.getApiKey())
                .build();

        GenerateContentResponse response = client.models.generateContent(
                "gemini-2.5-flash",
                prompt + "\n" + template,
                null
        );

        return response.text();
    }
}
