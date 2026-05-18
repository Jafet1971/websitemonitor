package de.fra_uas.websitemonitor.notification;

import de.fra_uas.websitemonitor.model.Notification;

/**
 * Mock implementation of email notification delivery.
 */
public class EmailNotificationSender implements NotificationSender {
    @Override
    public void send(Notification notification) {
        String email = notification.getSubscription().getUser().getEmail();
        String url   = notification.getSubscription().getWebsite().getUrl();
        // MOCK: In production this would call an SMTP/email API
        System.out.println("[EMAIL] To: " + email
                + " | Subject: Update detected on " + url
                + " | Body: " + notification.getMessage());
    }
}
