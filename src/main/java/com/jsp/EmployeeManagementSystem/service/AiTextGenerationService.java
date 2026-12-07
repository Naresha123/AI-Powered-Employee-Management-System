package com.jsp.EmployeeManagementSystem.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AiTextGenerationService {

    private final RestClient.Builder restClientBuilder;

    @Value("${ai.openai.api-key:}")
    private String apiKey;

    @Value("${ai.openai.model:gpt-4.1-mini}")
    private String model;

    public String generate(String instructions, String input, int maxOutputTokens) {
        if (apiKey == null || apiKey.isBlank()) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "AI features are not configured. Set OPENAI_API_KEY and restart the application.");
        }

        Map<String, Object> payload = Map.of(
                "model", model,
                "instructions", instructions,
                "input", input,
                "max_output_tokens", maxOutputTokens
        );
        try {
            Map<?, ?> response = restClientBuilder.build()
                    .post()
                    .uri("https://api.openai.com/v1/responses")
                    .header("Authorization", "Bearer " + apiKey)
                    .body(payload)
                    .retrieve()
                    .body(Map.class);

            String generatedText = extractOutputText(response);
            if (generatedText == null || generatedText.isBlank()) {
                throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "AI returned an empty response.");
            }
            return generatedText.trim();
        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,
                    "Could not generate AI text. Check the AI provider configuration and try again.");
        }
    }

    private String extractOutputText(Map<?, ?> response) {
        if (response == null || !(response.get("output") instanceof List<?> output)) {
            return null;
        }
        StringBuilder text = new StringBuilder();
        for (Object item : output) {
            if (!(item instanceof Map<?, ?> message) || !(message.get("content") instanceof List<?> content)) {
                continue;
            }
            for (Object part : content) {
                if (part instanceof Map<?, ?> textPart && "output_text".equals(textPart.get("type"))
                        && textPart.get("text") instanceof String value) {
                    if (!text.isEmpty()) text.append('\n');
                    text.append(value);
                }
            }
        }
        return text.toString();
    }
}
