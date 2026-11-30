package com.aistudyhelper.ai;

import com.aistudyhelper.model.ModelResponse;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Shared plumbing for the real AI providers: builds the HTTP call, enforces
 * the 30-second timeout, and parses the strict-JSON answer into a
 * ModelResponse. Providers only supply their endpoint, headers and body.
 */
public abstract class AbstractModelClient implements ModelClient {

    protected static final String SYSTEM_PROMPT = """
            You are a friendly educational tutor for students.
            Reply with ONLY a valid JSON object - no markdown, no extra text - with exactly these fields:
            "explanation"  (2-4 sentence beginner-friendly explanation),
            "example"      (one short real-life example),
            "keyPoints"    (array of 3-5 short strings).
            Adjust the vocabulary to the requested learning level.""";

    protected final String key;
    protected final ObjectMapper mapper;
    protected final HttpClient http;

    protected AbstractModelClient(String key, ObjectMapper mapper) {
        this.key = key;
        this.mapper = mapper;
        this.http = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(20))
                .build();
    }

    protected abstract String endpoint();

    protected abstract HttpRequest buildRequest(String prompt);

    protected abstract String extractText(String responseBody) throws Exception;

    @Override
    public boolean available() {
        return key != null && !key.isBlank();
    }

    @Override
    public boolean demo() {
        return false;
    }

    @Override
    public ModelResponse generate(String topic, String level) throws Exception {
        JsonNode json = callModel(topicPrompt(topic, level));
        return toResponse(json);
    }

    @Override
    public String raw(String prompt) throws Exception {
        HttpRequest request = buildRequest(prompt);
        HttpResponse<String> response = http.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() >= 300) {
            throw new IllegalStateException(modelName() + " returned HTTP " + response.statusCode());
        }
        String text = extractText(response.body());
        return stripFences(text);
    }

    /** One JSON call for a chat-style prompt, used by generate(). */
    private JsonNode callModel(String prompt) throws Exception {
        String text = raw(prompt);
        JsonNode node;
        try {
            node = mapper.readTree(text);
        } catch (Exception e) {
            // Some models wrap JSON in prose; fall back to the first {...} block.
            int start = text.indexOf('{');
            int end = text.lastIndexOf('}');
            if (start < 0 || end <= start) {
                throw new IllegalStateException(modelName() + " did not return valid JSON");
            }
            node = mapper.readTree(text.substring(start, end + 1));
        }
        return node;
    }

    private ModelResponse toResponse(JsonNode node) {
        String explanation = node.path("explanation").asText("");
        String example = node.path("example").asText("");
        List<String> keyPoints = new ArrayList<>();
        node.path("keyPoints").forEach(k -> {
            String s = k.asText("").trim();
            if (!s.isEmpty()) {
                keyPoints.add(s);
            }
        });
        if (explanation.isBlank() && keyPoints.isEmpty()) {
            throw new IllegalStateException(modelName() + " returned an empty response");
        }
        return new ModelResponse(modelName(), false, false, explanation, example, keyPoints);
    }

    protected String topicPrompt(String topic, String level) {
        String lvl = level == null || level.isBlank() ? "Beginner" : level;
        return "Topic: " + topic + "\nLearning level: " + lvl;
    }

    protected static String stripFences(String text) {
        String t = text.trim();
        if (t.startsWith("```")) {
            int nl = t.indexOf('\n');
            t = nl >= 0 ? t.substring(nl + 1) : "";
            int end = t.lastIndexOf("```");
            if (end >= 0) {
                t = t.substring(0, end);
            }
        }
        return t.trim();
    }
}
