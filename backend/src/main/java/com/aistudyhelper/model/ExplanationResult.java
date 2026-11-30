package com.aistudyhelper.model;

import java.util.List;

public record ExplanationResult(
        String summary,
        String disclaimer,
        List<ModelResponse> models,
        ComparisonResult comparison,
        List<PracticeQuestion> practiceQuestions,
        List<String> relatedTopics,
        String generatedAt) {
}
