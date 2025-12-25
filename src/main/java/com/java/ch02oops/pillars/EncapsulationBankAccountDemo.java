package com.java.ch02oops.pillars;

/**
 * Demonstrates encapsulation using the Banking domain:
 * private fields protect state, and public methods enforce business rules (invariants).
 */
public class EncapsulationBankAccountDemo {

    static class BankAccount {
        private final String accountNumber;
        private double balance;

        BankAccount(String accountNumber, double openingBalance) {
            if (accountNumber == null || accountNumber.trim().isEmpty()) {
                throw new IllegalArgumentException("Account number is required");
            }
            if (openingBalance < 0) {
                throw new IllegalArgumentException("Opening balance cannot be negative");
            }
            this.accountNumber = accountNumber;
            this.balance = openingBalance;
        }

        public String getAccountNumber() {
            return accountNumber;
        }

        public double getBalance() {
            return balance;
        }

        public void deposit(double amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Deposit amount must be positive");
            }
            balance += amount;
        }

        public void withdraw(double amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Withdrawal amount must be positive");
            }
            if (amount > balance) {
                throw new IllegalArgumentException("Insufficient balance");
            }
            balance -= amount;
        }
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC-101", 1000.0);
        account.deposit(500.0);
        account.withdraw(300.0);
        System.out.println(account.getAccountNumber() + " balance: " + account.getBalance());

        // Direct access like account.balance = -999 does not compile.
        try {
            account.withdraw(5000.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected invalid withdrawal: " + e.getMessage());
        }
    }
}
