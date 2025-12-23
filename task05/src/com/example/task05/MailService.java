package com.example.task05;

import java.util.*;
import java.util.function.Consumer;

public class MailService<T> implements Consumer<Sendable<T>> {
    private final Map<String, List<T>> mailBox = new HashMap<>();

    @Override
    public void accept(Sendable<T> sendable) {
        String to = sendable.getTo();
        T content = sendable.getContent();

        List<T> messages = mailBox.computeIfAbsent(to, k -> new ArrayList<>());
        messages.add(content);
    }

    public Map<String, List<T>> getMailBox() {
        return new AbstractMap<String, List<T>>() {
            @Override
            public Set<Entry<String, List<T>>> entrySet() {
                Set<Entry<String, List<T>>> entries = new HashSet<>();
                for (Entry<String, List<T>> entry : mailBox.entrySet()) {
                    entries.add(new SimpleEntry<>(entry.getKey(),
                            Collections.unmodifiableList(new ArrayList<>(entry.getValue()))));
                }
                return Collections.unmodifiableSet(entries);
            }

            @Override
            public List<T> get(Object key) {
                List<T> value = mailBox.get(key);
                return value != null ? Collections.unmodifiableList(value) : Collections.emptyList();
            }
        };
    }
}