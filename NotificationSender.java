package de.fra_uas.websitemonitor.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a registered user of the website monitor system.
 */
public class User {
    private String userId;
    private String name;
    private String email;
    private List<Subscription> subscriptions;

    public User(String userId, String name, String email) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.subscriptions = new ArrayList<>();
    }

    public void addSubscription(Subscription subscription) {
        subscriptions.add(subscription);
    }

    public void removeSubscription(Subscription subscription) {
        subscriptions.remove(subscription);
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public List<Subscription> getSubscriptions() { return subscriptions; }
}
