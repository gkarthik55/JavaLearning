package com.java.ch05collections.set;

import java.util.Set;
import java.util.TreeSet;

/**
 * Demonstrates TreeSet (sorted, unique elements) using Order Management amounts.
 *
 * Interview notes:
 * - Backed by a TreeMap (Red-Black balanced BST): O(log n) add/remove/contains.
 * - Elements are kept in natural sorted order (Comparable) or via a custom Comparator.
 * - Duplicate elements are ignored; null elements throw NullPointerException (Java 7+).
 */
public class TreeSetDemo {

    public static void main(String[] args) {
        Set<Integer> sortedOrderAmounts = new TreeSet<>();
        sortedOrderAmounts.add(1200);
        sortedOrderAmounts.add(650);
        sortedOrderAmounts.add(260);
        sortedOrderAmounts.add(420);
        sortedOrderAmounts.add(260); // duplicate ignored
        sortedOrderAmounts.add(330);

        System.out.println("Sorted unique order amounts: " + sortedOrderAmounts);

        try {
            sortedOrderAmounts.add(null);
        } catch (NullPointerException e) {
            System.out.println("TreeSet rejected null element (NullPointerException).");
        }
    }
}
