package com.java.ch01basics.programs;

/**
 * Prints the Fibonacci series up to a given maximum value in O(k) time and O(1) space,
 * where k is the number of printed terms.
 *
 * Interview note: Standard sequence starts at 0, 1. Uses long internally to prevent int overflow
 * for large maxValue inputs (including Integer.MAX_VALUE); use BigInteger for arbitrary precision.
 */
public class FibonacciSeries {

    public static void main(String[] args) {
        printFibonacciUpTo(25);
        printFibonacciUpTo(1);
        printFibonacciUpTo(0);
        printFibonacciUpTo(-1);
    }

    public static void printFibonacciUpTo(int maxValue) {
        System.out.print("Fibonacci up to " + maxValue + ": ");
        if (maxValue < 0) {
            System.out.println("(none - negative limit)");
            return;
        }

        long previous = 0;
        long current = 1;

        while (previous <= maxValue) {
            System.out.print(previous + " ");
            long next = previous + current;
            previous = current;
            current = next;
        }
        System.out.println();
    }
}
