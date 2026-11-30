package com.aistudyhelper.ai;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpRequest;
import java.util.Map;

/**
 * OpenAI chat-completions provider (gpt-4o-mini). Activated by the
 * OPENAI_API_KEY environment variable.
 */
public class OpenAiModelClient extends AbstractModelClient {

    private static final String NAME = "OpenAI GPT-4o mini";
    private static final String URL = "https://api.openai.com/v1/chat/completions";

    public OpenAiModelClient(String key, ObjectMapper mapper) {
        super(key, mapper);
    }

    @Override
    public String modelName() {
        return NAME;
    }

    @Override
    protected String endpoint() {
        return URL;
    }

    @Override
    protected HttpRequest buildRequest(String prompt) {
        Map<String, Object> message = Map.of("role", "system", "content", SYSTEM_PROMPT);
        Map<String, Object> user = Map.of("role", "user", "content", prompt);
        Map<String, Object> body = Map.of(
                "model", "gpt-4o-mini",
                "temperature", 0.6,
                "messages", new Object[]{message, user});
        try {
            return HttpRequest.newBuilder(URI.create(URL))
                    .timeout(java.time.Duration.ofSeconds(30))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + key)
                    .POST(HttpRequest.BodyPublishers.ofString(mapper.writeValueAsString(body)))
                    .build();
        } catch (Exception e) {
            throw new IllegalStateException("Could not build OpenAI request", e);
        }
    }

    @Override
    protected String extractText(String responseBody) throws Exception {
        return mapper.readTree(responseBody)
                .path("choices").path(0)
                .path("message").path("content")
                .asText("");
    }
}
