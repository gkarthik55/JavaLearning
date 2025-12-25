package com.java.ch02oops.pillars;

/**
 * Demonstrates interfaces defining a pure contract implemented by multiple classes
 * using the Notification System domain.
 * Interface fields are implicitly public static final; abstract methods are implicitly public abstract.
 */
public class InterfaceNotificationDemo {

    interface NotificationChannel {
        void send(String recipient, String message);
    }

    static class EmailNotification implements NotificationChannel {
        @Override
        public void send(String recipient, String message) {
            System.out.println("EMAIL -> " + recipient + ": " + message);
        }
    }

    static class SmsNotification implements NotificationChannel {
        @Override
        public void send(String recipient, String message) {
            System.out.println("SMS -> " + recipient + ": " + message);
        }
    }

    static class PushNotification implements NotificationChannel {
        @Override
        public void send(String recipient, String message) {
            System.out.println("PUSH -> " + recipient + ": " + message);
        }
    }

    public static void main(String[] args) {
        NotificationChannel email = new EmailNotification();
        NotificationChannel sms = new SmsNotification();
        NotificationChannel push = new PushNotification();

        email.send("user@example.com", "Order #O101 confirmed");
        sms.send("+91-90000-00001", "Order #O101 shipped");
        push.send("device-token-42", "Order #O101 delivered");
    }
}
