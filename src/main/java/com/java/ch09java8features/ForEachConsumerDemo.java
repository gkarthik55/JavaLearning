package com.java.ch09java8features;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

/**
 * Demonstrates Iterable.forEach() and the Consumer<T> functional interface
 * using Order Management amounts: anonymous class -> lambda -> method reference.
 */
public class ForEachConsumerDemo {

    public static void main(String[] args) {
        List<Integer> orderAmounts = Arrays.asList(100, 250, 500, 750, 1000);

        // 1. Anonymous inner class implementing Consumer<Integer>.
        Consumer<Integer> printConsumer = new Consumer<Integer>() {
            @Override
            public void accept(Integer amount) {
                System.out.println("Consumer class -> " + amount);
            }
        };
        orderAmounts.forEach(printConsumer);

        // 2. Concise lambda expression.
        System.out.println("\nLambda expression:");
        orderAmounts.forEach(amount -> System.out.println("Order amount -> " + amount));

        // 3. Method reference.
        System.out.println("\nMethod reference:");
        orderAmounts.forEach(System.out::println);
    }
}
