package com.java.ch06exceptionhandling;

/**
 * Demonstrates nested try-catch blocks using Order Processing:
 * inner blocks handle specific, recoverable steps independently while the outer catch
 * acts as a safety net for unexpected failures.
 */
public class NestedTryCatchDemo {

    public static void main(String[] args) {
        try {
            // Step 1: calculate unit price (fails independently).
            try {
                int unitPrice = 500 / 0;
                System.out.println("Unit price: " + unitPrice);
            } catch (ArithmeticException e) {
                System.out.println("Step 1 handled: " + e.getMessage());
            }

            // Step 2: write line-item slot (still executes because Step 1 was handled).
            try {
                int[] itemSlots = new int[3];
                itemSlots[3] = 100;
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Step 2 handled: " + e.getMessage());
            }

            System.out.println("Order validation finished with handled warnings.");
        } catch (Exception e) {
            System.out.println("Outer catch handled unexpected failure: " + e);
        }

        System.out.println("Normal flow continues.");
    }
}
