package com.aistudyhelper.ai;

import com.aistudyhelper.model.AgreementPoint;
import com.aistudyhelper.model.ComparisonResult;
import com.aistudyhelper.model.DifferencePoint;
import com.aistudyhelper.model.ExplanationResult;
import com.aistudyhelper.model.ModelResponse;
import com.aistudyhelper.model.PracticeQuestion;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Orchestrates one explanation request: asks all three models, writes the
 * final summary (via a live model when available, otherwise from demo
 * content), builds the agreement/difference comparison, and adds practice
 * questions.
 */
@Service
public class ExplanationService {

    public static final String DISCLAIMER =
            "AI answers can be incorrect or incomplete. Verify important facts with your textbook, "
                    + "class notes, or instructor.";

    private final ModelCouncil council;
    private final ObjectMapper mapper;

    public ExplanationService(ModelCouncil council, ObjectMapper mapper) {
        this.council = council;
        this.mapper = mapper;
    }

    public ExplanationResult explain(String topic, String level) {
        List<ModelResponse> responses = new ArrayList<>();
        for (ModelClient client : council.clients()) {
            try {
                responses.add(client.generate(topic, level));
            } catch (Exception e) {
                responses.add(ModelResponse.error(
                        client.modelName(),
                        client.demo(),
                        "This model could not answer this time. "
                                + friendlyReason(e) + " You can retry this card."));
            }
        }

        SummaryAndQuestions sq = buildSummaryAndQuestions(topic, level, responses);
        return new ExplanationResult(
                sq.summary(),
                DISCLAIMER,
                responses,
                buildComparison(responses),
                sq.questions(),
                sq.related(),
                Instant.now().toString());
    }

    private SummaryAndQuestions buildSummaryAndQuestions(String topic, String level,
                                                         List<ModelResponse> responses) {
        // Prefer a live model to write the summary and practice questions.
        var real = council.firstReal();
        if (real.isPresent()) {
            try {
                String raw = real.get().raw(summarizerPrompt(topic, level, responses));
                JsonNode node = mapper.readTree(stripFences(raw));
                String summary = node.path("summary").asText("");
                List<PracticeQuestion> questions = new ArrayList<>();
                node.path("practiceQuestions").forEach(q ->
                        questions.add(new PracticeQuestion(
                                q.path("question").asText(""),
                                q.path("answer").asText(""))));
                List<String> related = new ArrayList<>();
                node.path("relatedTopics").forEach(r -> {
                    String s = r.asText("").trim();
                    if (!s.isEmpty()) {
                        related.add(s);
                    }
                });
                if (!summary.isBlank() && !questions.isEmpty()) {
                    return new SummaryAndQuestions(summary, questions, related);
                }
            } catch (Exception ignored) {
                // fall through to the demo summary
            }
        }

        // Demo summary built from the canned content.
        DemoContent.Topic t = DemoContent.forTopic(topic);
        String note = council.firstReal().isEmpty()
                ? " (Demo response - the app is running without live AI model keys.)"
                : "";
        String summary = "Combined plain-language summary of \u201c" + topic + "\u201d" + note
                + ": " + t.explanation() + " A real-life way to remember it: " + t.example();
        List<PracticeQuestion> questions = t.questions().stream()
                .map(q -> new PracticeQuestion(q.question(), q.answer()))
                .toList();
        return new SummaryAndQuestions(summary, questions, t.related());
    }

    private String summarizerPrompt(String topic, String level, List<ModelResponse> responses) {
        StringBuilder sb = new StringBuilder();
        sb.append("A student asked about: ").append(topic)
                .append("\nLearning level: ").append(level == null ? "Beginner" : level)
                .append("\nThe three model answers were:\n");
        sb.append("[");
        for (int i = 0; i < responses.size(); i++) {
            ModelResponse r = responses.get(i);
            if (i > 0) {
                sb.append(",");
            }
            sb.append("{\"model\":\"").append(r.modelName().replace("\"", "'"))
                    .append("\",\"explanation\":\"").append(r.explanation().replace("\"", "'"))
                    .append("\"}");
        }
        sb.append("]\nProduce ONLY a valid JSON object with exactly these fields: ")
                .append("\"summary\" (a plain-language combined summary, under 250 words, that a student ")
                .append("can rely on), \"practiceQuestions\" (an array of exactly 3 objects, each with ")
                .append("\"question\" and \"answer\"), and \"relatedTopics\" (an array of 3-5 very short ")
                .append("connected topic names for further study). No markdown, JSON only.");
        return sb.toString();
    }

    private ComparisonResult buildComparison(List<ModelResponse> responses) {
        Map<String, List<ModelResponse>> byNorm = new LinkedHashMap<>();
        Map<String, String> original = new LinkedHashMap<>();
        for (ModelResponse r : responses) {
            if (r.error()) {
                continue;
            }
            for (String point : r.keyPoints()) {
                String norm = normalize(point);
                byNorm.computeIfAbsent(norm, k -> new ArrayList<>()).add(r);
                original.putIfAbsent(norm, point);
            }
        }
        List<AgreementPoint> agreements = new ArrayList<>();
        List<DifferencePoint> differences = new ArrayList<>();
        for (var entry : byNorm.entrySet()) {
            String point = original.get(entry.getKey());
            List<ModelResponse> who = entry.getValue();
            if (who.size() >= 2) {
                agreements.add(new AgreementPoint(point,
                        who.stream().map(ModelResponse::modelName).distinct().toList()));
            } else {
                differences.add(new DifferencePoint(point, who.get(0).modelName()));
            }
        }
        return new ComparisonResult(agreements, differences);
    }

    private static String normalize(String s) {
        return s.toLowerCase().replaceAll("[^a-z0-9\\s]", "").replaceAll("\\s+", " ").trim();
    }

    private static String stripFences(String text) {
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

    private static String friendlyReason(Exception e) {
        String msg = e.getMessage();
        if (msg == null || msg.isBlank()) {
            return "The model service did not respond.";
        }
        return msg;
    }

    private record SummaryAndQuestions(String summary, List<PracticeQuestion> questions,
                                       List<String> related) {
    }
}
