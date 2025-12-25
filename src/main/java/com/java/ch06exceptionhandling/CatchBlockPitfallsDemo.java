package com.java.ch06exceptionhandling;

/**
 * Demonstrates catch-block recovery vs. throwing a new exception inside a catch block
 * using a Payment fee calculation example.
 *
 * Interview note: An exception thrown inside a catch block is NOT handled by sibling catches
 * of the same try; finally still runs, and the new exception propagates to the caller.
 */
public class CatchBlockPitfallsDemo {

    public static void main(String[] args) {
        // 1. Safe fallback recovery inside catch.
        int amount = 500;
        int divisor = 0;
        try {
            int splitAmount = amount / divisor;
            System.out.println("Split amount: " + splitAmount);
        } catch (ArithmeticException e) {
            int fallbackDivisor = 2; // safe non-zero fallback
            System.out.println("Fallback split amount: " + (amount / fallbackDivisor));
        }

        // 2. Exception thrown inside catch propagates past the block (finally still executes).
        try {
            try {
                int result = 50 / 0;
                System.out.println(result);
            } catch (ArithmeticException e) {
                System.out.println("Primary catch encountered: " + e.getMessage());
                int brokenFallback = 50 / 0; // throws a new ArithmeticException
                System.out.println(brokenFallback);
            } finally {
                System.out.println("Inner finally still ran.");
            }
        } catch (ArithmeticException e) {
            System.out.println("Outer caller caught exception thrown from catch block: " + e.getMessage());
        }
    }
}
