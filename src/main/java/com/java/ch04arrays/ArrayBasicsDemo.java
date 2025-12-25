package com.java.ch04arrays;

import java.util.Arrays;

/**
 * Demonstrates declaring, allocating, initializing, and traversing a 1D primitive array
 * using the Order Management domain.
 *
 * Interview notes:
 * - Arrays are fixed-size objects stored on the heap; accessing an invalid index throws
 *   ArrayIndexOutOfBoundsException.
 * - Use array.length (field), String.length() (method), and Collection.size() (method).
 */
public class ArrayBasicsDemo {

    public static void main(String[] args) {
        // 1. Declare and allocate a fixed-size array of 5 ints (default value is 0).
        int[] orderAmounts = new int[5];
        System.out.println("Default values: " + Arrays.toString(orderAmounts));

        // 2. Assign values by 0-based index.
        orderAmounts[0] = 100;
        orderAmounts[1] = 250;
        orderAmounts[2] = 500;
        orderAmounts[3] = 750;
        orderAmounts[4] = 1200;

        // 3. Traverse using an index-based for loop.
        for (int i = 0; i < orderAmounts.length; i++) {
            System.out.println("Order[" + i + "] amount: " + orderAmounts[i]);
        }

        // 4. Out-of-bounds access fails at runtime.
        try {
            int invalid = orderAmounts[5];
            System.out.println(invalid);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index access caught: " + e.getMessage());
        }
    }
}
