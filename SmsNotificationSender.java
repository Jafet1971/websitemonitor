package de.fra_uas.websitemonitor.model;

/**
 * Represents a user's subscription to monitor a specific website.
 */
public class Subscription {
    private String subscriptionId;
    private User user;
    private Website website;
    private int frequencyMinutes;
    private NotificationChannel notificationChannel;
    private boolean active;

    public Subscription(String subscriptionId, User user, Website website,
                        int frequencyMinutes, NotificationChannel notificationChannel) {
        this.subscriptionId = subscriptionId;
        this.user = user;
        this.website = website;
        this.frequencyMinutes = frequencyMinutes;
        this.notificationChannel = notificationChannel;
        this.active = true;
    }

    public void cancel() {
        this.active = false;
    }

    public void modify(int newFrequencyMinutes, NotificationChannel newChannel) {
        this.frequencyMinutes = newFrequencyMinutes;
        this.notificationChannel = newChannel;
    }

    public String getSubscriptionId() { return subscriptionId; }
    public User getUser() { return user; }
    public Website getWebsite() { return website; }
    public int getFrequencyMinutes() { return frequencyMinutes; }
    public NotificationChannel getNotificationChannel() { return notificationChannel; }
    public boolean isActive() { return active; }
}
