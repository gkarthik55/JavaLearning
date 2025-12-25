package com.java.ch06exceptionhandling;

/**
 * Demonstrates common unchecked exceptions, catch-block ordering (specific -> general),
 * Java 7+ multi-catch, and evaluation order inside array assignment using Order Management.
 *
 * Interview rules:
 * - Catch blocks must go from most specific subtype to most general supertype;
 *   placing catch (Exception e) before specific subclasses causes a compile error.
 * - In array[index] = expr, the RHS expression may throw before the array bounds check runs.
 */
public class MultipleCatchOrderDemo {

    public static void main(String[] args) {
        // 1. RHS (30 / 0) throws ArithmeticException BEFORE array bounds check for index 5.
        handleScenario("Divide before bounds check", () -> {
            int[] orderTotals = new int[5];
            orderTotals[5] = 30 / 0;
        });

        // 2. ArrayIndexOutOfBoundsException.
        handleScenario("Invalid index", () -> {
            int[] orderTotals = new int[5];
            System.out.println(orderTotals[10]);
        });

        // 3. NumberFormatException.
        handleScenario("Invalid numeric amount", () -> Integer.parseInt("ABC"));

        // 4. NullPointerException (falls through to general Exception catch).
        handleScenario("Null customer reference", () -> {
            String customerName = null;
            System.out.println(customerName.length());
        });

        // 5. Java 7+ multi-catch for unrelated sibling exceptions sharing one handler.
        try {
            int[] orderTotals = {100, 200};
            System.out.println(orderTotals[5]);
        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Multi-catch handled: " + e.getClass().getSimpleName());
        }
    }

    private static void handleScenario(String label, Runnable action) {
        try {
            action.run();
        } catch (ArithmeticException e) {
            System.out.println(label + " -> ArithmeticException");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(label + " -> ArrayIndexOutOfBoundsException");
        } catch (NumberFormatException e) {
            System.out.println(label + " -> NumberFormatException");
        } catch (Exception e) {
            // Must be last; placing this before specific catches does not compile.
            System.out.println(label + " -> General Exception (" + e.getClass().getSimpleName() + ")");
        }
    }
}
