package com.java.ch12designpatterns.abstractfactory;

/**
 * Demonstrates the Abstract Factory pattern using the Notification System domain:
 * each factory creates a FAMILY of matching products (a formatter and a sender) for one channel.
 *
 * Interview rules:
 * - Factory creates one product type; Abstract Factory creates several related products that must
 *   be used together (an email formatter must be paired with an email sender).
 * - NotificationService depends only on the interfaces, so switching channels needs no change to it (DIP, OCP).
 * - Adding a new family (for example Push) is easy; adding a new product type to every family is hard.
 */
public class NotificationAbstractFactoryDemo {

    interface MessageFormatter {
        String format(String message);
    }

    interface MessageSender {
        void send(String recipient, String formattedMessage);
    }

    // Abstract factory: creates one matching family of products.
    interface NotificationKitFactory {
        MessageFormatter createFormatter();

        MessageSender createSender();
    }

    static class EmailFormatter implements MessageFormatter {
        @Override
        public String format(String message) {
            return "Dear customer, " + message + " Regards, Support Team";
        }
    }

    static class EmailSender implements MessageSender {
        @Override
        public void send(String recipient, String formattedMessage) {
            System.out.println("Email to " + recipient + ": " + formattedMessage);
        }
    }

    static class SmsFormatter implements MessageFormatter {
        @Override
        public String format(String message) {
            return message; // SMS keeps the text short
        }
    }

    static class SmsSender implements MessageSender {
        @Override
        public void send(String recipient, String formattedMessage) {
            System.out.println("SMS to " + recipient + ": " + formattedMessage);
        }
    }

    static class EmailKitFactory implements NotificationKitFactory {
        @Override
        public MessageFormatter createFormatter() {
            return new EmailFormatter();
        }

        @Override
        public MessageSender createSender() {
            return new EmailSender();
        }
    }

    static class SmsKitFactory implements NotificationKitFactory {
        @Override
        public MessageFormatter createFormatter() {
            return new SmsFormatter();
        }

        @Override
        public MessageSender createSender() {
            return new SmsSender();
        }
    }

    static class NotificationService {
        private final MessageFormatter formatter;
        private final MessageSender sender;

        NotificationService(NotificationKitFactory factory) {
            this.formatter = factory.createFormatter();
            this.sender = factory.createSender();
        }

        void notifyCustomer(String recipient, String message) {
            sender.send(recipient, formatter.format(message));
        }
    }

    public static void main(String[] args) {
        String message = "Order ORD-101 has been shipped.";

        new NotificationService(new EmailKitFactory()).notifyCustomer("arun@example.com", message);
        new NotificationService(new SmsKitFactory()).notifyCustomer("+91-9000000000", message);
    }
}
