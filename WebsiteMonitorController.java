package de.fra_uas.websitemonitor.notification;

import de.fra_uas.websitemonitor.model.Notification;

/**
 * Mock implementation of SMS notification delivery.
 */
public class SmsNotificationSender implements NotificationSender {
    @Override
    public void send(Notification notification) {
        String user = notification.getSubscription().getUser().getName();
        String url  = notification.getSubscription().getWebsite().getUrl();
        // MOCK: In production this would call an SMS gateway API
        System.out.println("[SMS] To: " + user
                + " | " + url + " has been updated. " + notification.getMessage());
    }
}
