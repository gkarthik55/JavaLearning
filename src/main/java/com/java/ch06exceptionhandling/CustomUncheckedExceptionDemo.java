package com.java.ch06exceptionhandling;

/**
 * Demonstrates a custom unchecked exception (extends RuntimeException) using the Banking domain.
 *
 * Interview takeaway:
 * - Extending RuntimeException creates an UNCHECKED exception: callers are NOT forced
 *   by the compiler to catch it or declare throws.
 * - Commonly used in modern Spring/enterprise services for domain rule or state violations
 *   handled centrally (e.g., global exception handler).
 */
public class CustomUncheckedExceptionDemo {

    static class InvalidAccountStateException extends RuntimeException {
        private static final long serialVersionUID = 1L;

        public InvalidAccountStateException(String message) {
            super(message);
        }
    }

    static class BankAccount {
        private final String accountNumber;
        private boolean frozen;
        private double balance;

        BankAccount(String accountNumber, double balance, boolean frozen) {
            this.accountNumber = accountNumber;
            this.balance = balance;
            this.frozen = frozen;
        }

        public void debit(double amount) {
            if (frozen) {
                throw new InvalidAccountStateException("Account " + accountNumber + " is frozen");
            }
            balance -= amount;
        }

        public double getBalance() {
            return balance;
        }
    }

    public static void main(String[] args) {
        BankAccount frozenAccount = new BankAccount("ACC-202", 5000.0, true);

        try {
            frozenAccount.debit(500.0);
        } catch (InvalidAccountStateException e) {
            System.out.println("Operation blocked: " + e.getMessage());
        }

        System.out.println("Balance unchanged: " + frozenAccount.getBalance());
    }
}
