package com.aistudyhelper.ai;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Assembles the "model council": three clients, one per provider. A real
 * client is used when its API key is present in the environment
 * (OPENAI_API_KEY / GEMINI_API_KEY / ANTHROPIC_API_KEY); otherwise a demo
 * client with the same role answers from canned content so the app always
 * works.
 */
@Component
public class ModelCouncil {

    public record ModelStatus(String name, boolean available, boolean demo) {
    }

    private final List<ModelClient> clients;

    public ModelCouncil(ObjectMapper mapper) {
        List<ModelClient> list = new ArrayList<>();
        String openAiKey = System.getenv("OPENAI_API_KEY");
        String geminiKey = System.getenv("GEMINI_API_KEY");
        String anthropicKey = System.getenv("ANTHROPIC_API_KEY");

        list.add(hasKey(openAiKey)
                ? new OpenAiModelClient(openAiKey, mapper)
                : DemoModelClient.forProvider("OpenAI GPT-4o mini (demo)", "In short, ", 0));
        list.add(hasKey(geminiKey)
                ? new GeminiModelClient(geminiKey, mapper)
                : DemoModelClient.forProvider("Google Gemini Flash (demo)", "Simply put, ", 1));
        list.add(hasKey(anthropicKey)
                ? new AnthropicModelClient(anthropicKey, mapper)
                : DemoModelClient.forProvider("Anthropic Claude Haiku (demo)", "Here is the plain version: ", 2));
        this.clients = List.copyOf(list);
    }

    private static boolean hasKey(String key) {
        return key != null && !key.isBlank();
    }

    public List<ModelClient> clients() {
        return clients;
    }

    /** First live (non-demo) client, used to write the final summary. */
    public Optional<ModelClient> firstReal() {
        return clients.stream().filter(c -> c.available() && !c.demo()).findFirst();
    }

    public List<ModelStatus> status() {
        return clients.stream()
                .map(c -> new ModelStatus(c.modelName(), c.available(), c.demo()))
                .toList();
    }
}
