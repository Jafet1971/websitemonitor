package de.fra_uas.websitemonitor.repository;

import de.fra_uas.websitemonitor.model.Subscription;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * In-memory store for Subscription objects.
 * In production this would be backed by a database.
 */
public class SubscriptionRepository {

    private final Map<String, Subscription> store = new HashMap<>();

    public void save(Subscription subscription) {
        store.put(subscription.getSubscriptionId(), subscription);
    }

    public void delete(String subscriptionId) {
        store.remove(subscriptionId);
    }

    public List<Subscription> findAllActive() {
        return store.values().stream()
                .filter(Subscription::isActive)
                .collect(Collectors.toList());
    }

    public List<Subscription> findAll() {
        return new ArrayList<>(store.values());
    }
}
