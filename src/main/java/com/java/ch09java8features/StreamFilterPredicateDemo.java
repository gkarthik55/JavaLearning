package com.java.ch09java8features;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

/**
 * Demonstrates Stream filter() and the Predicate<T> functional interface using Order Management amounts:
 * traditional loop -> filter with lambda -> filter with a Predicate object.
 *
 * Interview takeaway:
 * filter() keeps the elements for which the Predicate returns true. It is an intermediate operation,
 * so nothing runs until a terminal operation such as reduce() is called.
 */
public class StreamFilterPredicateDemo {

    public static void main(String[] args) {
        List<Integer> orderAmounts = Arrays.asList(120, 500, 350, 1200, 800, 90);

        // 1. Traditional loop: total of bulk orders (amount >= 500).
        int loopTotal = 0;
        for (int amount : orderAmounts) {
            if (amount >= 500) {
                loopTotal += amount;
            }
        }
        System.out.println("Bulk order total (loop): " + loopTotal);

        // 2. Stream with a lambda.
        int streamTotal = orderAmounts.stream()
                .filter(amount -> amount >= 500)
                .reduce(0, Integer::sum);
        System.out.println("Bulk order total (stream + lambda): " + streamTotal);

        // 3. The same rule as a reusable Predicate.
        Predicate<Integer> isBulkOrder = new Predicate<Integer>() {
            @Override
            public boolean test(Integer amount) {
                return amount >= 500;
            }
        };
        int predicateTotal = orderAmounts.stream()
                .filter(isBulkOrder)
                .reduce(0, Integer::sum);
        System.out.println("Bulk order total (stream + Predicate): " + predicateTotal);
    }
}
