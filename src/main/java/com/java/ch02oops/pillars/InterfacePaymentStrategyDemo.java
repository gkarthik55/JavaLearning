package com.java.ch02oops.pillars;

/**
 * Industry-relevant interface example using the Payment Processing domain.
 * Also illustrates runtime polymorphism, Strategy pattern, Open/Closed (OCP),
 * and Dependency Inversion (DIP): CheckoutService depends on PaymentMethod, not concrete classes.
 */
public class InterfacePaymentStrategyDemo {

    interface PaymentMethod {
        void pay(double amount);
    }

    static class UpiPayment implements PaymentMethod {
        @Override
        public void pay(double amount) {
            System.out.println("Processing UPI payment: " + amount);
        }
    }

    static class CardPayment implements PaymentMethod {
        @Override
        public void pay(double amount) {
            System.out.println("Processing card payment: " + amount);
        }
    }

    static class CheckoutService {
        public void checkout(PaymentMethod paymentMethod, double amount) {
            paymentMethod.pay(amount);
        }
    }

    public static void main(String[] args) {
        CheckoutService checkoutService = new CheckoutService();
        checkoutService.checkout(new UpiPayment(), 500.0);
        checkoutService.checkout(new CardPayment(), 1000.0);
    }
}
