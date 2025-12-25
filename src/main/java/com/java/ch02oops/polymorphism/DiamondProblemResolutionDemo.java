package com.java.ch02oops.polymorphism;

/**
 * Demonstrates resolving the diamond problem with Java 8 interface default methods
 * using the Notification System domain.
 *
 * Java default-method resolution rules (highest precedence first):
 * 1. A method declared in a class or superclass always wins over an interface default.
 * 2. The most specific sub-interface default wins.
 * 3. If still ambiguous, the class must override and disambiguate with InterfaceName.super.method().
 */
public class DiamondProblemResolutionDemo {

    interface NotificationChannel {
        default void notifyUser(String message) {
            System.out.println("Generic notification: " + message);
        }
    }

    interface EmailNotification extends NotificationChannel {
        @Override
        default void notifyUser(String message) {
            System.out.println("Email notification: " + message);
        }
    }

    interface SmsNotification extends NotificationChannel {
        @Override
        default void notifyUser(String message) {
            System.out.println("SMS notification: " + message);
        }
    }

    static class UrgentNotificationService implements EmailNotification, SmsNotification {
        @Override
        public void notifyUser(String message) {
            // Explicitly pick SmsNotification's default to resolve the diamond ambiguity.
            SmsNotification.super.notifyUser(message);
        }
    }

    public static void main(String[] args) {
        UrgentNotificationService service = new UrgentNotificationService();
        service.notifyUser("Account login from new device");
    }
}
