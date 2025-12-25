package com.java.ch09java8features;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Demonstrates lazy evaluation and short-circuiting in the Stream API using Order Management amounts.
 *
 * Interview rules:
 * - Intermediate operations (filter, map) are lazy: they run only when a terminal operation is called.
 * - Elements flow through the pipeline one at a time, not stage by stage.
 * - Short-circuit operations such as findFirst() stop processing as soon as a result is found.
 */
public class StreamLazyEvaluationDemo {

    static boolean isBulkOrder(int amount) {
        System.out.println("  filter -> " + amount);
        return amount >= 500;
    }

    static int applyDiscount(int amount) {
        System.out.println("  map    -> " + amount);
        return amount - (amount / 10);
    }

    public static void main(String[] args) {
        List<Integer> orderAmounts = Arrays.asList(120, 350, 800, 1200, 90);

        // 1. No terminal operation: nothing is printed.
        System.out.println("Pipeline without a terminal operation:");
        orderAmounts.stream()
                .filter(StreamLazyEvaluationDemo::isBulkOrder)
                .map(StreamLazyEvaluationDemo::applyDiscount);

        // 2. findFirst() stops after 800; 1200 and 90 are never touched.
        System.out.println("\nFirst bulk order after 10% discount:");
        Optional<Integer> firstBulkOrder = orderAmounts.stream()
                .filter(StreamLazyEvaluationDemo::isBulkOrder)
                .map(StreamLazyEvaluationDemo::applyDiscount)
                .findFirst();
        System.out.println("Result: " + firstBulkOrder.orElse(0));
    }
}
