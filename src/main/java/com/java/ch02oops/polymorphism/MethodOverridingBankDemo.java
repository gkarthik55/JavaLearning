package com.java.ch02oops.polymorphism;

/**
 * Demonstrates Method Overriding (runtime polymorphism) using the Banking domain:
 * - An overriding method can widen access (protected -> public), never narrow it.
 * - Available methods are checked against the reference type at compile time;
 *   the overridden implementation runs based on the actual object type at runtime.
 */
public class MethodOverridingBankDemo {

    static class BankAccount {
        private final String accountNumber;
        private final double balance;

        BankAccount(String accountNumber, double balance) {
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        public String getAccountNumber() {
            return accountNumber;
        }

        public double getBalance() {
            return balance;
        }

        protected double calculateMonthlyInterest() {
            return 0.0;
        }

        protected void printStatementHeader() {
            System.out.println("Statement for account: " + accountNumber);
        }
    }

    static class SavingsAccount extends BankAccount {
        SavingsAccount(String accountNumber, double balance) {
            super(accountNumber, balance);
        }

        @Override
        public double calculateMonthlyInterest() { // widened from protected to public
            return getBalance() * 0.04 / 12;
        }

        public String getSavingsBenefitSummary() {
            return "4% annual interest, zero minimum balance";
        }
    }

    public static void main(String[] args) {
        BankAccount account = new SavingsAccount("ACC-101", 12000.0);
        account.printStatementHeader(); // inherited from BankAccount
        System.out.println("Monthly interest: " + account.calculateMonthlyInterest()); // SavingsAccount override
        // account.getSavingsBenefitSummary(); // compile error: reference type BankAccount does not declare it
    }
}
