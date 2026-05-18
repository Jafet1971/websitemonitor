package de.fra_uas.websitemonitor.model;

/**
 * Represents a notification generated when a website update is detected.
 */
public class Notification {
    private String notificationId;
    private Subscription subscription;
    private String message;
    private long timestamp;

    public Notification(String notificationId, Subscription subscription, String message) {
        this.notificationId = notificationId;
        this.subscription = subscription;
        this.message = message;
        this.timestamp = System.currentTimeMillis();
    }

    public String getNotificationId() { return notificationId; }
    public Subscription getSubscription() { return subscription; }
    public String getMessage() { return message; }
    public long getTimestamp() { return timestamp; }
}
