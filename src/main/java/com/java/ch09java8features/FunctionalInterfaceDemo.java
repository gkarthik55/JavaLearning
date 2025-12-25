package com.java.ch09java8features;

/**
 * Demonstrates a Functional Interface (Single Abstract Method / SAM) using the Payment Processing domain.
 *
 * Interview rules:
 * - A functional interface has EXACTLY ONE abstract method.
 * - It may still declare any number of default, static, and java.lang.Object methods.
 * - @FunctionalInterface is optional but recommended so the compiler enforces the SAM contract.
 *
 * Note: double keeps the example simple; production money handling needs a stronger representation.
 */
public class FunctionalInterfaceDemo {

    @FunctionalInterface
    interface DiscountPolicy {
        double apply(double total);

        default String description() {
            return "Standard discount policy";
        }
    }

    static class FlatTenPercentDiscount implements DiscountPolicy {
        @Override
        public double apply(double total) {
            return total * 0.90;
        }
    }

    public static void main(String[] args) {
        DiscountPolicy policy = new FlatTenPercentDiscount();
        double orderTotal = 1000.0;

        System.out.println(policy.description());
        System.out.println("Original total: " + orderTotal);
        System.out.println("Discounted total: " + policy.apply(orderTotal));
    }
}
