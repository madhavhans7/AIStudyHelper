package com.aistudyhelper.ai;

import com.aistudyhelper.model.ModelResponse;

/**
 * A single AI model that can explain a topic. Each provider (OpenAI, Gemini,
 * Anthropic) implements this interface; the demo client implements it too so
 * the app works without any API keys.
 */
public interface ModelClient {

    /** Human-readable model name shown in the UI. */
    String modelName();

    /** True when a real API key is configured and this client is live. */
    boolean available();

    /** True when responses are canned demo content rather than a live model. */
    boolean demo();

    /** Generate a structured explanation for the topic at the given level. */
    ModelResponse generate(String topic, String level) throws Exception;

    /** Free-form text generation used for the final summary and practice questions. */
    String raw(String prompt) throws Exception;
}
