package com.java.ch02oops.polymorphism;

/**
 * Demonstrates multiple interface inheritance with conflicting Java 8 default methods
 * using the Notification System domain.
 * When two unrelated interfaces define the same default method, the implementing class
 * MUST override it to resolve the ambiguity (otherwise compilation fails).
 */
public class DefaultMethodConflictDemo {

    interface EmailNotifier {
        default void send(String recipient, String message) {
            System.out.println("EMAIL default -> " + recipient + ": " + message);
        }
    }

    interface SmsNotifier {
        default void send(String recipient, String message) {
            System.out.println("SMS default -> " + recipient + ": " + message);
        }
    }

    static class MultiChannelAlertService implements EmailNotifier, SmsNotifier {
        // Removing this override causes a compile-time error due to conflicting defaults.
        @Override
        public void send(String recipient, String message) {
            EmailNotifier.super.send(recipient, message);
            SmsNotifier.super.send(recipient, message);
        }
    }

    public static void main(String[] args) {
        MultiChannelAlertService alertService = new MultiChannelAlertService();
        alertService.send("oncall@example.com", "Payment gateway latency spike");
    }
}
