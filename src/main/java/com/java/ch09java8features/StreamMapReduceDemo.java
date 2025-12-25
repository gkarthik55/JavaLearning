package com.java.ch09java8features;

import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Stream;

/**
 * Demonstrates Stream map() and reduce() using Order Management amounts:
 * shows both the concise pipeline and the underlying Function / BinaryOperator types.
 */
public class StreamMapReduceDemo {

    public static void main(String[] args) {
        List<Integer> orderAmounts = Arrays.asList(100, 200, 300, 400, 500);

        // 1. Concise lambda + method reference pipeline (double each amount, then sum).
        int totalDoubled = orderAmounts.stream()
                .map(amount -> amount * 2)
                .reduce(0, Integer::sum);
        System.out.println("Doubled total (lambda + method ref): " + totalDoubled);

        // 2. Expanded form showing the exact functional interfaces behind map() and reduce().
        Function<Integer, Integer> doubleAmount = new Function<Integer, Integer>() {
            @Override
            public Integer apply(Integer amount) {
                return amount * 2;
            }
        };

        BinaryOperator<Integer> sumOperator = new BinaryOperator<Integer>() {
            @Override
            public Integer apply(Integer accumulated, Integer current) {
                return accumulated + current;
            }
        };

        Stream<Integer> amountStream = orderAmounts.stream();
        Stream<Integer> doubledStream = amountStream.map(doubleAmount);
        int expandedResult = doubledStream.reduce(0, sumOperator);
        System.out.println("Doubled total (expanded interfaces): " + expandedResult);
    }
}
