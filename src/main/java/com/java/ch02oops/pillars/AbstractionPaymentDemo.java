package com.java.ch02oops.pillars;

/**
 * Demonstrates abstraction using an abstract class with constructor chaining,
 * shared state, concrete helper logic, and abstract methods in the Payment Processing domain.
 *
 * Interview note: Since Java 8, interfaces can also have default and static methods,
 * so saying "interfaces provide 100% abstraction" is no longer strictly accurate.
 */
public class AbstractionPaymentDemo {

    abstract static class PaymentProcessor {
        private final String transactionId;

        // Abstract classes can have constructors (invoked via super() from subclasses).
        protected PaymentProcessor(String transactionId) {
            System.out.println("PaymentProcessor initialized: " + transactionId);
            this.transactionId = transactionId;
        }

        public String getTransactionId() {
            return transactionId;
        }

        public void process(double amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }
            executePayment(amount);
        }

        protected abstract void executePayment(double amount);
    }

    static class UpiPaymentProcessor extends PaymentProcessor {
        private final String upiId;

        UpiPaymentProcessor(String transactionId, String upiId) {
            super(transactionId);
            this.upiId = upiId;
        }

        @Override
        protected void executePayment(double amount) {
            System.out.println("[" + getTransactionId() + "] Paid " + amount + " via UPI (" + upiId + ")");
        }
    }

    static class CardPaymentProcessor extends PaymentProcessor {
        private final String lastFourDigits;

        CardPaymentProcessor(String transactionId, String lastFourDigits) {
            super(transactionId);
            this.lastFourDigits = lastFourDigits;
        }

        @Override
        protected void executePayment(double amount) {
            System.out.println("[" + getTransactionId() + "] Paid " + amount + " via Card (**** " + lastFourDigits + ")");
        }
    }

    public static void main(String[] args) {
        PaymentProcessor upi = new UpiPaymentProcessor("TXN-1001", "user@upi");
        PaymentProcessor card = new CardPaymentProcessor("TXN-1002", "4242");

        upi.process(500.0);
        card.process(1250.0);
    }
}
