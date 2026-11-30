package com.aistudyhelper.ai;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpRequest;
import java.util.List;
import java.util.Map;

/**
 * Google Gemini provider (gemini-2.0-flash). Activated by the
 * GEMINI_API_KEY environment variable.
 */
public class GeminiModelClient extends AbstractModelClient {

    private static final String NAME = "Google Gemini Flash";
    private static final String URL =
            "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent";

    public GeminiModelClient(String key, ObjectMapper mapper) {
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
        Map<String, Object> part = Map.of("text", SYSTEM_PROMPT + "\n\n" + prompt);
        Map<String, Object> content = Map.of("parts", List.of(part));
        Map<String, Object> body = Map.of(
                "contents", List.of(content),
                "generationConfig", Map.of("responseMimeType", "application/json"));
        try {
            return HttpRequest.newBuilder(URI.create(URL + "?key=" + key))
                    .timeout(java.time.Duration.ofSeconds(30))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(mapper.writeValueAsString(body)))
                    .build();
        } catch (Exception e) {
            throw new IllegalStateException("Could not build Gemini request", e);
        }
    }

    @Override
    protected String extractText(String responseBody) throws Exception {
        return mapper.readTree(responseBody)
                .path("candidates").path(0)
                .path("content").path("parts").path(0)
                .path("text")
                .asText("");
    }
}
