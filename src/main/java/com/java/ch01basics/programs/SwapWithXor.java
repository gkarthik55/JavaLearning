package com.java.ch01basics.programs;

/**
 * Swaps two integers without a temporary variable using bitwise XOR (^).
 * Unlike arithmetic swap, XOR never overflows int.
 *
 * Interview caveat: Do not XOR a variable with itself (e.g., arr[i] ^= arr[i]),
 * because x ^ x == 0 and the value is lost.
 */
public class SwapWithXor {

    public static void main(String[] args) {
        int first = 4;
        int second = 5;

        System.out.println("Before swap -> first=" + first + ", second=" + second);

        first = first ^ second;
        second = first ^ second; // (first ^ second) ^ second == original first
        first = first ^ second;  // (first ^ second) ^ first == original second

        System.out.println("After swap  -> first=" + first + ", second=" + second);
    }
}
