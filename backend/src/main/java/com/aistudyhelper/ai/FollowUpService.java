package com.aistudyhelper.ai;

import com.aistudyhelper.model.FollowUpResult;
import org.springframework.stereotype.Service;

/**
 * Answers a student's follow-up question about the summary they just read.
 * Uses the first live model when available; otherwise gives a demo answer
 * built from the canned content.
 */
@Service
public class FollowUpService {

    private final ModelCouncil council;

    public FollowUpService(ModelCouncil council) {
        this.council = council;
    }

    public FollowUpResult answer(String topic, String summary, String question) {
        var real = council.firstReal();
        if (real.isPresent()) {
            try {
                String prompt = "A student read this summary about \u201c" + topic + "\u201d:\n"
                        + trimTo(summary, 1200)
                        + "\n\nThe student's follow-up question is: \u201c" + question + "\u201d\n"
                        + "Answer the follow-up question helpfully in 2-4 plain sentences. "
                        + "Plain text only, no markdown, no headers.";
                String answer = real.get().raw(prompt);
                if (answer != null && !answer.isBlank()) {
                    return new FollowUpResult(answer, real.get().modelName(), false);
                }
            } catch (Exception ignored) {
                // fall through to the demo answer
            }
        }

        String answer = demoAnswer(question);
        return new FollowUpResult(answer, "Demo follow-up assistant", true);
    }

    private String demoAnswer(String question) {
        if (DemoContent.isKnownTopic(question)) {
            DemoContent.Topic t = DemoContent.forTopic(question);
            return "Good question! Based on what the models already explained about " + t.title()
                    + ": " + firstSentence(t.explanation())
                    + " If you want to go deeper on \u201c" + question + "\u201d, try rephrasing it as "
                    + "a smaller question, or ask your instructor for the latest detail. "
                    + "(Demo answer - connect live AI model keys for real follow-up answers.)";
        }
        return "Good question! Here is how I would approach \u201c" + question + "\u201d: first re-read "
                + "the summary above and find the part closest to your question, then answer it in your "
                + "own words, and finally check your textbook or instructor for anything that is still "
                + "unclear. That rephrasing step is usually where the understanding happens. "
                + "(Demo answer - connect live AI model keys for real follow-up answers.)";
    }

    private static String firstSentence(String text) {
        int dot = text.indexOf(". ");
        return dot > 0 ? text.substring(0, dot + 1) : text;
    }

    private static String trimTo(String text, int max) {
        return text == null || text.length() <= max ? text : text.substring(0, max) + "\u2026";
    }
}
