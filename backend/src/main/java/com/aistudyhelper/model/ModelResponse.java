package com.aistudyhelper.model;

import java.util.List;

/**
 * Structured answer returned by one AI model (real or demo).
 */
public record ModelResponse(
        String modelName,
        boolean demo,
        boolean error,
        String explanation,
        String example,
        List<String> keyPoints) {

    public static ModelResponse error(String modelName, boolean demo, String message) {
        return new ModelResponse(modelName, demo, true, message, "", List.of());
    }
}
