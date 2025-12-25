package com.java.ch06exceptionhandling;

/**
 * Demonstrates try-catch-finally execution flow in three scenarios using Banking calculations:
 * 1. Normal execution (no exception).
 * 2. Exception caught by a matching catch block.
 * 3. Exception NOT caught by a mismatched catch block (finally still runs before propagation).
 *
 * Interview note: finally executes whether an exception is thrown or caught,
 * except in rare cases like System.exit(), JVM crash, or an infinite loop before finally.
 */
public class TryCatchFinallyDemo {

    public static void main(String[] args) {
        System.out.println("1. No exception:");
        divideFee(100, 4);

        System.out.println("\n2. Matching catch:");
        divideFee(100, 0);

        System.out.println("\n3. Mismatched catch (finally still runs before propagation):");
        try {
            unhandledDivision(100, 0);
        } catch (ArithmeticException e) {
            System.out.println("Caller caught propagated exception: " + e);
        }
    }

    private static void divideFee(int totalFee, int splitCount) {
        try {
            int share = totalFee / splitCount;
            System.out.println("Fee per account: " + share);
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        } finally {
            System.out.println("finally executed (divideFee)");
        }
    }

    private static void unhandledDivision(int totalFee, int splitCount) {
        try {
            int share = totalFee / splitCount;
            System.out.println("Fee per account: " + share);
        } catch (NullPointerException e) {
            System.out.println("Wrong catch block (will not run)");
        } finally {
            System.out.println("finally executed (unhandledDivision)");
        }
        // Unreachable when ArithmeticException is thrown above.
        System.out.println("Rest of unhandledDivision");
    }
}
