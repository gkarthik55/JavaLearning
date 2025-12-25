package com.java.ch05collections.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Classic interview coding example: sorting integers by their last digit using
 * an anonymous Comparator class and its equivalent Java 8 lambda expression.
 *
 * Contract pitfall fixed:
 * Returning only 1 or -1 (without 0 for equal keys) violates the Comparator contract
 * and can throw IllegalArgumentException in TimSort. Use Integer.compare() instead.
 */
public class ComparatorLastDigitDemo {

    public static void main(String[] args) {
        List<Integer> orderCodes = Arrays.asList(356, 212, 851, 464, 148, 702);

        // 1. Anonymous inner class Comparator.
        List<Integer> sortedWithAnonymous = new ArrayList<>(orderCodes);
        Comparator<Integer> byLastDigitAnonymous = new Comparator<Integer>() {
            @Override
            public int compare(Integer first, Integer second) {
                return Integer.compare(first % 10, second % 10);
            }
        };
        sortedWithAnonymous.sort(byLastDigitAnonymous);
        System.out.println("Sorted by last digit (anonymous class): " + sortedWithAnonymous);

        // 2. Equivalent Java 8 lambda expression.
        List<Integer> sortedWithLambda = new ArrayList<>(orderCodes);
        sortedWithLambda.sort((first, second) -> Integer.compare(first % 10, second % 10));
        System.out.println("Sorted by last digit (lambda):          " + sortedWithLambda);
    }
}
