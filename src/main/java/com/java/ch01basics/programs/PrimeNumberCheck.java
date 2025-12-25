package com.java.ch01basics.programs;

/**
 * Checks whether an integer is prime in O(sqrt(n)) time and O(1) space.
 *
 * Uses i <= number / i instead of i * i <= number to avoid int overflow,
 * and handles edge cases: values <= 1, 2, even numbers, and small composites like 4.
 */
public class PrimeNumberCheck {

    public static void main(String[] args) {
        int[] samples = {-5, 0, 1, 2, 3, 4, 6, 7, 29, 49};

        for (int number : samples) {
            System.out.println(number + " -> prime? " + isPrime(number));
        }
    }

    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        if (number == 2) {
            return true;
        }
        if (number % 2 == 0) {
            return false;
        }

        // Only odd divisors up to sqrt(number) need to be checked.
        for (int i = 3; i <= number / i; i += 2) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}
