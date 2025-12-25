package com.java.ch04arrays;

import java.util.Arrays;

/**
 * Demonstrates passing arrays to methods using the Order Management domain.
 *
 * Interview note: Arrays are objects, so Java passes a copy of the array reference by value.
 * Modifying elements inside the method IS visible to the caller, while reassigning the parameter
 * variable is NOT.
 */
public class ArrayMethodParameterDemo {

    public static int calculateTotalAmount(int[] orderAmounts) {
        if (orderAmounts == null) {
            return 0;
        }
        int total = 0;
        for (int amount : orderAmounts) {
            total += amount;
        }
        return total;
    }

    public static void applyFlatDiscount(int[] orderAmounts, int discount) {
        if (orderAmounts == null) {
            return;
        }
        for (int i = 0; i < orderAmounts.length; i++) {
            orderAmounts[i] = Math.max(0, orderAmounts[i] - discount);
        }
    }

    public static void main(String[] args) {
        int[] orderAmounts = {100, 580, 350, 460, 80};

        System.out.println("Orders: " + Arrays.toString(orderAmounts));
        System.out.println("Total amount: " + calculateTotalAmount(orderAmounts));

        applyFlatDiscount(orderAmounts, 50);
        System.out.println("After discount (mutated via passed reference): " + Arrays.toString(orderAmounts));
        System.out.println("Discounted total: " + calculateTotalAmount(orderAmounts));
    }
}
