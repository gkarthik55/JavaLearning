package com.java.ch02oops.pillars;

/**
 * Demonstrates Java 8 static methods in interfaces using the Payment Processing domain.
 *
 * Interview rules:
 * - Static interface methods belong ONLY to the interface, NOT to implementing classes.
 * - Call them via InterfaceName.method() (e.g., PaymentMethod.isValidAmount(amount)).
 * - Implementing classes do NOT inherit or override them.
 */
public class InterfaceStaticMethodDemo {

    interface PaymentMethod {
        void pay(double amount);

        default void printReceipt(double amount) {
            System.out.println("Receipt generated for amount: " + amount);
        }

        // Static helper method belongs strictly to the interface.
        static boolean isValidAmount(double amount) {
            return amount > 0;
        }
    }

    static class UpiPayment implements PaymentMethod {
        @Override
        public void pay(double amount) {
            if (!PaymentMethod.isValidAmount(amount)) {
                throw new IllegalArgumentException("Invalid payment amount: " + amount);
            }
            System.out.println("Processing UPI payment: " + amount);
            printReceipt(amount);
        }
    }

    public static void main(String[] args) {
        System.out.println("Is 500 valid? " + PaymentMethod.isValidAmount(500.0));
        System.out.println("Is -10 valid? " + PaymentMethod.isValidAmount(-10.0));

        // UpiPayment.isValidAmount(...); // compile error: static interface methods are not inherited

        PaymentMethod payment = new UpiPayment();
        payment.pay(500.0);
    }
}
