package com.resumeBuilder.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class OpenAIService {

    private final WebClient webClient;

    public OpenAIService(@Value("${openai.api.key}") String apiKey,
                         @Value("${openai.api.url}") String apiUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(apiUrl)
                .defaultHeader("Authorization", "Bearer " + apiKey)
                .build();
    }

    /**
     * Generate a resume summary given role & skills.
     * Returns generated text or empty if failure.
     */
    public String generateSummary(String jobRole, String skills) {
        if (jobRole == null && skills == null) return "";

        String prompt = "You are a helpful resume assistant. Generate a concise professional resume summary "
                + (jobRole != null ? ("for a " + jobRole) : "") 
                + (skills != null ? (" with skills: " + skills) : "")
                + ". Keep it ~2-3 sentences.";

        Map<String, Object> body = new HashMap<>();
        body.put("model", "gpt-4o-mini"); // adjust model as available
        List<Map<String, String>> messages = List.of(
                Map.of("role", "system", "content", "You are a resume writing assistant."),
                Map.of("role", "user", "content", prompt)
        );
        body.put("messages", messages);
        body.put("max_tokens", 200);

        try {
            Map response = webClient.post()
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            if (response == null) return "";

            List choices = (List) response.get("choices");
            if (choices == null || choices.isEmpty()) return "";
            Map first = (Map) choices.get(0);
            Map message = (Map) first.get("message");
            return message == null ? "" : message.get("content").toString().trim();
        } catch (Exception ex) {
            ex.printStackTrace();
            return "";
        }
    }
}
