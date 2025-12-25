package com.java.ch12designpatterns.factory;

/**
 * Demonstrates the Factory pattern using the Notification System domain:
 * the caller asks the factory for a channel by type and never calls a concrete constructor.
 *
 * Interview rules:
 * - Factory centralizes object creation and returns an interface type, so callers depend on the contract.
 * - Fail fast for unknown input instead of returning null.
 * - Adding a new channel means one new class plus one new case here (a simple factory trades some OCP
 *   for simplicity). A Map<ChannelType, Supplier<NotificationChannel>> registry removes the switch.
 * - Factory (one product) vs Abstract Factory (a family of related products): see the abstractfactory package.
 */
public class NotificationFactoryDemo {

    enum ChannelType {
        EMAIL, SMS, PUSH
    }

    interface NotificationChannel {
        void sendNotification(String recipient, String message);
    }

    static class EmailNotification implements NotificationChannel {
        @Override
        public void sendNotification(String recipient, String message) {
            System.out.println("Email to " + recipient + ": " + message);
        }
    }

    static class SmsNotification implements NotificationChannel {
        @Override
        public void sendNotification(String recipient, String message) {
            System.out.println("SMS to " + recipient + ": " + message);
        }
    }

    static class PushNotification implements NotificationChannel {
        @Override
        public void sendNotification(String recipient, String message) {
            System.out.println("Push to " + recipient + ": " + message);
        }
    }

    static class NotificationFactory {
        static NotificationChannel createChannel(ChannelType type) {
            switch (type) {
                case EMAIL:
                    return new EmailNotification();
                case SMS:
                    return new SmsNotification();
                case PUSH:
                    return new PushNotification();
                default:
                    throw new IllegalArgumentException("Unsupported channel: " + type);
            }
        }
    }

    public static void main(String[] args) {
        NotificationChannel email = NotificationFactory.createChannel(ChannelType.EMAIL);
        NotificationChannel sms = NotificationFactory.createChannel(ChannelType.SMS);

        email.sendNotification("arun@example.com", "Order ORD-101 has been shipped");
        sms.sendNotification("+91-9000000000", "Order ORD-101 has been shipped");
    }
}
