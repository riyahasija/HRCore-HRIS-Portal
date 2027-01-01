package com.workSync.workSync.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class LlmService {
    private final RestClient client = RestClient.create("https://api.groq.com/openai/v1");

    @Value("${groq.api.key}") private String key;
    @Value("${groq.model}") private String model;

    public String ask(String system, String data) {
        Map<?, ?> res = client.post()
                .uri("/chat/completions")
                .header("Authorization", "Bearer " + key)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("model", model, "messages", List.of(
                        Map.of("role", "system", "content", system),
                        Map.of("role", "user", "content", data))))
                .retrieve()
                .body(Map.class);

        Map<?, ?> choice = (Map<?, ?>) ((List<?>) res.get("choices")).get(0);
        return (String) ((Map<?, ?>) choice.get("message")).get("content");
    }
}
