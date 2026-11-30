package com.aistudyhelper.history;

import com.aistudyhelper.model.ExplanationResult;
import com.aistudyhelper.model.HistorySummary;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * In-memory search history. Survives for the lifetime of the server process;
 * a database (H2/MySQL) is a planned later step.
 */
@Service
public class HistoryService {

    public record Entry(long id, String topic, String level, String timestamp,
                        ExplanationResult result) {
    }

    private final AtomicLong sequence = new AtomicLong(0);
    private final Map<Long, Entry> store = new ConcurrentHashMap<>();

    public Entry save(String topic, String level, ExplanationResult result) {
        long id = sequence.incrementAndGet();
        Entry entry = new Entry(id, topic, level, Instant.now().toString(), result);
        store.put(id, entry);
        return entry;
    }

    public List<HistorySummary> summaries() {
        return store.values().stream()
                .sorted(Comparator.comparingLong(Entry::id).reversed())
                .map(e -> new HistorySummary(e.id(), e.topic(), e.level(), e.timestamp()))
                .toList();
    }

    public Optional<Entry> get(long id) {
        return Optional.ofNullable(store.get(id));
    }

    public boolean delete(long id) {
        return store.remove(id) != null;
    }
}
