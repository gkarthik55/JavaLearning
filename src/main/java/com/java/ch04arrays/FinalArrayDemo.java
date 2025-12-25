package com.java.ch04arrays;

import java.util.Arrays;

/**
 * Demonstrates the effect of the final keyword on an array variable using Order Management.
 *
 * Interview takeaway: Marking an array reference final prevents REASSIGNING the reference
 * to another array, NOT modifying the elements inside the array.
 * For unmodifiable data, expose Collections.unmodifiableList(...) or return defensive copies (clone()).
 */
public class FinalArrayDemo {

    public static void main(String[] args) {
        final int[] orderAmounts = {100, 200, 300, 400, 500};
        int[] updatedAmounts = {600, 700, 800, 900, 1000};

        // Modifying elements inside a final array IS allowed.
        for (int i = 0; i < orderAmounts.length; i++) {
            orderAmounts[i] = orderAmounts[i] + 50;
        }
        System.out.println("Modified elements of final array: " + Arrays.toString(orderAmounts));

        // Reassigning the final array reference does NOT compile.
        // orderAmounts = updatedAmounts; // compile error: cannot assign a value to final variable 'orderAmounts'
        System.out.println("Separate array remains unchanged: " + Arrays.toString(updatedAmounts));
    }
}
