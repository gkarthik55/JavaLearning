package com.java.ch02oops.pillars;

/**
 * Industry-relevant abstraction example using the Notification System domain.
 * An abstract base class fits well when subclasses share common state (recipient, message)
 * and workflow, while each subclass defines its delivery mechanism.
 */
public class AbstractionNotificationDemo {

    abstract static class BaseNotification {
        private final String recipient;
        private final String message;

        protected BaseNotification(String recipient, String message) {
            this.recipient = recipient;
            this.message = message;
        }

        public String getRecipient() {
            return recipient;
        }

        public String getMessage() {
            return message;
        }

        public abstract void send();
    }

    static class EmailNotification extends BaseNotification {
        private final String subject;

        EmailNotification(String recipient, String subject, String message) {
            super(recipient, message);
            this.subject = subject;
        }

        @Override
        public void send() {
            System.out.println("Sending EMAIL to " + getRecipient()
                    + " | Subject: " + subject + " | Body: " + getMessage());
        }
    }

    static class SmsNotification extends BaseNotification {
        SmsNotification(String recipient, String message) {
            super(recipient, message);
        }

        @Override
        public void send() {
            System.out.println("Sending SMS to " + getRecipient()
                    + " | Text: " + getMessage());
        }
    }

    public static void main(String[] args) {
        BaseNotification email = new EmailNotification(
                "user@example.com", "Order Confirmed", "Your order #O101 is confirmed.");
        BaseNotification sms = new SmsNotification(
                "+91-90000-00001", "Order #O101 shipped.");

        email.send();
        sms.send();
    }
}
