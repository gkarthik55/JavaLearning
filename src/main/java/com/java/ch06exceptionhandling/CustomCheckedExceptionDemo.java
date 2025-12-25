package com.java.ch06exceptionhandling;

/**
 * Demonstrates a custom checked exception using the Banking domain
 * (matches Core Java Interview Example Library).
 *
 * Interview takeaway:
 * - Extending Exception creates a CHECKED exception: callers must catch it or declare throws.
 * - Use checked exceptions for recoverable business conditions callers are expected to handle
 *   (e.g., InsufficientFundsException), and unchecked exceptions (e.g., IllegalArgumentException)
 *   for invalid arguments or programming bugs.
 */
public class CustomCheckedExceptionDemo {

    static class InsufficientFundsException extends Exception {
        private static final long serialVersionUID = 1L;

        public InsufficientFundsException(String message) {
            super(message);
        }
    }

    static class BankAccount {
        private double balance;

        BankAccount(double openingBalance) {
            if (openingBalance < 0) {
                throw new IllegalArgumentException("Opening balance cannot be negative");
            }
            this.balance = openingBalance;
        }

        public void withdraw(double amount) throws InsufficientFundsException {
            if (amount <= 0) {
                throw new IllegalArgumentException("Withdrawal amount must be positive");
            }
            if (amount > balance) {
                throw new InsufficientFundsException(
                        "Insufficient balance: requested " + amount + ", available " + balance);
            }
            balance -= amount;
        }

        public double getBalance() {
            return balance;
        }
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000.0);

        try {
            account.withdraw(1500.0);
        } catch (InsufficientFundsException e) {
            System.out.println("Withdrawal rejected: " + e.getMessage());
        }

        System.out.println("Remaining balance: " + account.getBalance());
    }
}
