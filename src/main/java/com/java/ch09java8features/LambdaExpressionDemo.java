package com.java.ch09java8features;

/**
 * Compares implementing a functional interface with an anonymous inner class vs. a Java 8
 * lambda expression using the Payment Processing domain.
 *
 * Interview takeaway:
 * Lambdas eliminate boilerplate for single-abstract-method interfaces, and unlike anonymous classes,
 * 'this' inside a lambda refers to the enclosing class instance rather than the lambda itself.
 */
public class LambdaExpressionDemo {

    @FunctionalInterface
    interface DiscountPolicy {
        double apply(double total);
    }

    public static void main(String[] args) {
        double orderTotal = 2000.0;

        // 1. Pre-Java 8: anonymous inner class.
        DiscountPolicy anonymousPolicy = new DiscountPolicy() {
            @Override
            public double apply(double total) {
                return total * 0.90;
            }
        };

        // 2. Java 8+: concise lambda expression.
        DiscountPolicy lambdaPolicy = total -> total * 0.85;

        System.out.println("Anonymous class (10% off): " + anonymousPolicy.apply(orderTotal));
        System.out.println("Lambda expression (15% off): " + lambdaPolicy.apply(orderTotal));
    }
}
