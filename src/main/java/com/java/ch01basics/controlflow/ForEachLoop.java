package com.java.ch01basics.controlflow;

import java.util.Arrays;

/**
 * Demonstrates the enhanced for-each loop and when to use a standard index-based for loop instead
 * using Order Management amounts.
 */
public class ForEachLoop {

    public static void main(String[] args) {
        int[] orderAmounts = {100, 250, 650, 380, 800};

        // Best for clean read-only traversal of arrays and Iterable collections.
        System.out.println("For-each traversal:");
        for (int amount : orderAmounts) {
            System.out.println("Order amount: " + amount);
        }

        // Limitation 1: reassigning the loop variable does NOT modify the underlying array.
        for (int amount : orderAmounts) {
            amount = amount * 2;
        }
        System.out.println("Array unchanged after for-each assignment: " + Arrays.toString(orderAmounts));

        // Limitation 2: no built-in index and forward-only single-step iteration.
        System.out.println("Reverse traversal (requires index loop):");
        for (int i = orderAmounts.length - 1; i >= 0; i--) {
            System.out.println("Index " + i + ": " + orderAmounts[i]);
        }

        // Limitation 3: comparing two arrays position-by-position requires an index loop.
        int[] revisedAmounts = {100, 540, 650, 300, 800};
        System.out.println("Unchanged order positions:");
        for (int i = 0; i < orderAmounts.length; i++) {
            if (orderAmounts[i] == revisedAmounts[i]) {
                System.out.println("Index " + i + " unchanged (" + orderAmounts[i] + ")");
            }
        }
    }
}
