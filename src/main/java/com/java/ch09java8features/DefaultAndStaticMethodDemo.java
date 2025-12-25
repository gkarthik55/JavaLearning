package com.java.ch09java8features;

/**
 * Demonstrates Java 8 default and static interface methods using the Notification System domain.
 *
 * Interview rules:
 * - A default method gives an interface a method body, so existing implementations keep compiling.
 * - If a class inherits the same default method from two interfaces, it MUST override it
 *   (the "diamond problem"), and may call each version with InterfaceName.super.method().
 * - A static interface method belongs only to the interface: call it as InterfaceName.method().
 *
 * Related: com.java.ch02oops.pillars.InterfaceStaticMethodDemo shows static methods in the Payment domain.
 */
public class DefaultAndStaticMethodDemo {

    interface EmailChannel {
        default void send(String message) {
            System.out.println("Email sent: " + message);
        }

        static boolean isValidMessage(String message) {
            return message != null && !message.trim().isEmpty();
        }
    }

    interface SmsChannel {
        default void send(String message) {
            System.out.println("SMS sent: " + message);
        }
    }

    // Without this override, the class fails to compile: both interfaces provide send().
    static class NotificationService implements EmailChannel, SmsChannel {
        @Override
        public void send(String message) {
            if (!EmailChannel.isValidMessage(message)) {
                throw new IllegalArgumentException("Message is required");
            }
            EmailChannel.super.send(message);
            SmsChannel.super.send(message);
        }
    }

    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.send("Order ORD-101 has been shipped");

        System.out.println("Is blank message valid? " + EmailChannel.isValidMessage("  "));
    }
}
