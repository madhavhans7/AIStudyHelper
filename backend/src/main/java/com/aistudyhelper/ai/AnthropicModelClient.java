package com.aistudyhelper.ai;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpRequest;
import java.util.List;
import java.util.Map;

/**
 * Anthropic Claude provider (claude-3-5-haiku). Activated by the
 * ANTHROPIC_API_KEY environment variable.
 */
public class AnthropicModelClient extends AbstractModelClient {

    private static final String NAME = "Anthropic Claude Haiku";
    private static final String URL = "https://api.anthropic.com/v1/messages";

    public AnthropicModelClient(String key, ObjectMapper mapper) {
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
        Map<String, Object> user = Map.of("role", "user", "content", prompt);
        Map<String, Object> body = Map.of(
                "model", "claude-3-5-haiku-latest",
                "max_tokens", 900,
                "system", SYSTEM_PROMPT,
                "messages", List.of(user));
        try {
            return HttpRequest.newBuilder(URI.create(URL))
                    .timeout(java.time.Duration.ofSeconds(30))
                    .header("Content-Type", "application/json")
                    .header("x-api-key", key)
                    .header("anthropic-version", "2023-06-01")
                    .POST(HttpRequest.BodyPublishers.ofString(mapper.writeValueAsString(body)))
                    .build();
        } catch (Exception e) {
            throw new IllegalStateException("Could not build Anthropic request", e);
        }
    }

    @Override
    protected String extractText(String responseBody) throws Exception {
        return mapper.readTree(responseBody)
                .path("content").path(0)
                .path("text")
                .asText("");
    }
}
