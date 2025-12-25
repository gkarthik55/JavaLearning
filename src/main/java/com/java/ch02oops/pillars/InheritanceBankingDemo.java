package com.java.ch02oops.pillars;

/**
 * Industry-relevant inheritance example using the Banking domain (genuine is-a relationship).
 *
 * Design note: Prefer subclasses only for genuine is-a relationships with distinct behavior.
 * Classifying a Patient as INPATIENT/OUTPATIENT/EMERGENCY is better modeled with an EncounterType
 * enum on Patient rather than subclasses, avoiding duplicate/contradictory state.
 */
public class InheritanceBankingDemo {

    static class BankAccount {
        private final String accountNumber;
        private double balance;

        BankAccount(String accountNumber, double openingBalance) {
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
            balance += amount;
        }

        public double calculateMonthlyInterest() {
            return 0.0;
        }

        @Override
        public String toString() {
            return "accountNumber='" + accountNumber + "', balance=" + balance;
        }
    }

    static class SavingsAccount extends BankAccount {
        private final double annualInterestRate;

        SavingsAccount(String accountNumber, double openingBalance, double annualInterestRate) {
            super(accountNumber, openingBalance);
            this.annualInterestRate = annualInterestRate;
        }

        @Override
        public double calculateMonthlyInterest() {
            return getBalance() * annualInterestRate / 12;
        }

        @Override
        public String toString() {
            return "SavingsAccount{" + super.toString()
                    + ", monthlyInterest=" + calculateMonthlyInterest() + "}";
        }
    }

    static class CurrentAccount extends BankAccount {
        private final double overdraftLimit;

        CurrentAccount(String accountNumber, double openingBalance, double overdraftLimit) {
            super(accountNumber, openingBalance);
            this.overdraftLimit = overdraftLimit;
        }

        @Override
        public String toString() {
            return "CurrentAccount{" + super.toString()
                    + ", overdraftLimit=" + overdraftLimit + "}";
        }
    }

    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount(
                "ACC-101", 12000.0, 0.04);
        savings.deposit(3000.0);
        System.out.println(savings);

        BankAccount current = new CurrentAccount(
                "ACC-202", 25000.0, 10000.0);
        System.out.println(current);
    }
}
