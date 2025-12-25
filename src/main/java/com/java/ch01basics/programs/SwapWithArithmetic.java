package com.java.ch01basics.programs;

/**
 * Swaps two integers without a temporary variable using addition and subtraction.
 *
 * Interview caveat: first + second can overflow int when values are large
 * (e.g., Integer.MAX_VALUE). Prefer a temp variable in production code.
 */
public class SwapWithArithmetic {

    public static void main(String[] args) {
        int first = 4;
        int second = 5;

        System.out.println("Before swap -> first=" + first + ", second=" + second);

        first = first + second; // 9
        second = first - second; // 4
        first = first - second; // 5

        System.out.println("After swap  -> first=" + first + ", second=" + second);
    }
}
