package com.java.ch02oops.polymorphism;

/**
 * Demonstrates Runtime Polymorphism (Dynamic Method Dispatch) using the Banking domain.
 * Overridden instance methods are resolved at runtime based on the actual object type,
 * not the reference variable type. (Fields and static methods are NOT polymorphic.)
 */
public class RuntimePolymorphismBankDemo {

    static class BankAccount {
        private final double balance;

        BankAccount(double balance) {
            this.balance = balance;
        }

        public double getBalance() {
            return balance;
        }

        public double calculateMonthlyInterest() {
            return 0.0;
        }
    }

    static class SavingsAccount extends BankAccount {
        private static final double ANNUAL_INTEREST_PERCENT = 4;

        SavingsAccount(double balance) {
            super(balance);
        }

        @Override
        public double calculateMonthlyInterest() {
            return getBalance() * ANNUAL_INTEREST_PERCENT / 100 / 12;
        }
    }

    static class CurrentAccount extends BankAccount {
        CurrentAccount(double balance) {
            super(balance);
        }

        @Override
        public double calculateMonthlyInterest() {
            return 0.0;
        }
    }

    static class FixedDepositAccount extends BankAccount {
        private static final double ANNUAL_INTEREST_PERCENT = 7;

        FixedDepositAccount(double balance) {
            super(balance);
        }

        @Override
        public double calculateMonthlyInterest() {
            return getBalance() * ANNUAL_INTEREST_PERCENT / 100 / 12;
        }
    }

    public static void main(String[] args) {
        double balance = 12000.0;

        BankAccount accountRef;

        accountRef = new SavingsAccount(balance);
        System.out.println("Savings monthly interest: " + accountRef.calculateMonthlyInterest());

        accountRef = new CurrentAccount(balance);
        System.out.println("Current monthly interest: " + accountRef.calculateMonthlyInterest());

        accountRef = new FixedDepositAccount(balance);
        System.out.println("FD monthly interest:      " + accountRef.calculateMonthlyInterest());
    }
}
