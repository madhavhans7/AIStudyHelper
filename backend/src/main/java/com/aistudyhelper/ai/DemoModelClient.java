package com.aistudyhelper.ai;

import com.aistudyhelper.model.ModelResponse;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Demo model client. Returns canned educational content so the whole
 * application is demonstrable without any API keys. Each instance plays the
 * role of one of the three planned providers and marks its responses as demo.
 */
@Component
public class DemoModelClient implements ModelClient {

    private final String roleName;
    private final String opener;
    private final int variant;

    public DemoModelClient() {
        this("Demo Model A", "In short, ", 0);
    }

    private DemoModelClient(String roleName, String opener, int variant) {
        this.roleName = roleName;
        this.opener = opener;
        this.variant = variant;
    }

    public static DemoModelClient forProvider(String providerLabel, String opener, int variant) {
        return new DemoModelClient(providerLabel, opener, variant);
    }

    @Override
    public String modelName() {
        return roleName;
    }

    @Override
    public boolean available() {
        return true;
    }

    @Override
    public boolean demo() {
        return true;
    }

    @Override
    public ModelResponse generate(String topic, String level) {
        DemoContent.Topic t = DemoContent.forTopic(topic);
        String levelNote = switch (level == null ? "" : level.toLowerCase()) {
            case "advanced" -> " (Advanced level: key concepts are assumed known.)";
            case "intermediate" -> " (Intermediate level: terms are used but briefly defined.)";
            default -> "";
        };
        // Each demo model adds its own study tip so the comparison view shows
        // both agreements (shared points) and differences (model-specific tips).
        String[] tips = {
                "Start with the definition in your own words, then read the example.",
                "Try drawing a simple diagram of this idea - it helps memory.",
                "Connect this to something you already know from daily life."
        };
        java.util.ArrayList<String> points = new java.util.ArrayList<>(t.keyPoints());
        points.add(tips[variant % tips.length]);
        return new ModelResponse(
                modelName(),
                true,
                false,
                opener + t.explanation() + levelNote,
                t.example(),
                points);
    }

    @Override
    public String raw(String prompt) {
        // Used only as a fallback when no live model is configured: return the
        // demo summary + practice questions in the same JSON shape.
        DemoContent.Topic t = DemoContent.forTopic(prompt);
        StringBuilder q = new StringBuilder("[");
        for (int i = 0; i < t.questions().size(); i++) {
            if (i > 0) {
                q.append(",");
            }
            DemoContent.Question question = t.questions().get(i);
            q.append("{\"question\":\"").append(question.question().replace("\"", "'"))
                    .append("\",\"answer\":\"").append(question.answer().replace("\"", "'"))
                    .append("\"}");
        }
        q.append("]");
        return "{\"summary\":\"" + t.explanation().replace("\"", "'") + "\","
                + "\"practiceQuestions\":" + q + "}";
    }
}
