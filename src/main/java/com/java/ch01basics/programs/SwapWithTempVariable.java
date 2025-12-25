package com.java.ch01basics.programs;

/**
 * Swaps two numbers using a temporary variable.
 * Recommended approach in real code: clearest, avoids overflow, and works for any type.
 */
public class SwapWithTempVariable {

    public static void main(String[] args) {
        int first = 4;
        int second = 5;

        System.out.println("Before swap -> first=" + first + ", second=" + second);

        int temp = first;
        first = second;
        second = temp;

        System.out.println("After swap  -> first=" + first + ", second=" + second);
    }
}
