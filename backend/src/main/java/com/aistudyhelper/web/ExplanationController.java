package com.aistudyhelper.web;

import com.aistudyhelper.ai.ExplanationService;
import com.aistudyhelper.ai.FollowUpService;
import com.aistudyhelper.ai.ModelCouncil;
import com.aistudyhelper.history.HistoryService;
import com.aistudyhelper.model.ExplanationRequest;
import com.aistudyhelper.model.ExplanationResult;
import com.aistudyhelper.model.FollowUpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * REST API for AI Study Helper.
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {"http://localhost:5173", "http://127.0.0.1:5173"})
public class ExplanationController {

    private static final int MAX_TOPIC_LENGTH = 300;

    private final ExplanationService explanationService;
    private final HistoryService historyService;
    private final ModelCouncil council;
    private final FollowUpService followUpService;

    public ExplanationController(ExplanationService explanationService,
                                 HistoryService historyService,
                                 ModelCouncil council,
                                 FollowUpService followUpService) {
        this.explanationService = explanationService;
        this.historyService = historyService;
        this.council = council;
        this.followUpService = followUpService;
    }

    @PostMapping("/explanations")
    public ResponseEntity<?> explain(@RequestBody ExplanationRequest request) {
        String topic = request == null || request.topic() == null ? "" : request.topic().trim();
        if (topic.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Please enter a topic or question"));
        }
        if (topic.length() > MAX_TOPIC_LENGTH) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Topic is limited to " + MAX_TOPIC_LENGTH + " characters"));
        }
        String level = request.level() == null || request.level().isBlank()
                ? "Beginner" : request.level().trim();

        ExplanationResult result = explanationService.explain(topic, level);
        historyService.save(topic, level, result);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/followup")
    public ResponseEntity<?> followUp(@RequestBody FollowUpRequest request) {
        String question = request == null || request.question() == null
                ? "" : request.question().trim();
        if (question.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Please enter a follow-up question"));
        }
        if (question.length() > 500) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Follow-up question is limited to 500 characters"));
        }
        String topic = request.topic() == null ? "" : request.topic();
        String summary = request.summary() == null ? "" : request.summary();
        return ResponseEntity.ok(followUpService.answer(topic, summary, question));
    }

    @GetMapping("/history")
    public ResponseEntity<?> history() {
        return ResponseEntity.ok(historyService.summaries());
    }

    @GetMapping("/history/{id}")
    public ResponseEntity<?> historyItem(@PathVariable long id) {
        return historyService.get(id)
                .<ResponseEntity<?>>map(e -> ResponseEntity.ok(e.result()))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "History entry not found")));
    }

    @DeleteMapping("/history/{id}")
    public ResponseEntity<?> deleteHistory(@PathVariable long id) {
        if (historyService.delete(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "History entry not found"));
    }

    @GetMapping("/health")
    public ResponseEntity<?> health() {
        return ResponseEntity.ok(Map.of(
                "status", "ok",
                "app", "AI Study Helper",
                "models", council.status()));
    }
}
