package com.java.ch08multithreading;

/**
 * Demonstrates inter-thread communication with wait() and notifyAll() using Banking:
 * a withdrawal waits until a deposit makes enough balance available.
 *
 * Interview rules:
 * - wait(), notify() and notifyAll() must be called while holding the object's lock (inside synchronized).
 * - wait() RELEASES the lock and sleeps until notified; Thread.sleep() keeps the lock.
 * - Always call wait() inside a while loop that re-checks the condition (spurious wakeups, several waiters).
 * - Prefer notifyAll() unless exactly one waiter can ever proceed.
 */
public class WaitNotifyDemo {

    static class BankAccount {
        private int balance;

        BankAccount(int openingBalance) {
            this.balance = openingBalance;
        }

        synchronized void withdraw(int amount) throws InterruptedException {
            System.out.println("Withdraw " + amount + " requested");
            while (balance < amount) {
                System.out.println("Balance " + balance + " is low, waiting for deposit...");
                wait(); // releases the lock so deposit() can run
            }
            balance -= amount;
            System.out.println("Withdraw completed, balance: " + balance);
        }

        synchronized void deposit(int amount) {
            balance += amount;
            System.out.println("Deposit completed, balance: " + balance);
            notifyAll(); // wake waiting withdrawals so they re-check the balance
        }
    }

    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount(10000);

        Thread withdrawThread = new Thread(() -> {
            try {
                account.withdraw(15000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "withdraw-thread");

        Thread depositThread = new Thread(() -> account.deposit(10000), "deposit-thread");

        withdrawThread.start();
        Thread.sleep(300); // let the withdrawal start waiting first (demo only)
        depositThread.start();

        withdrawThread.join();
        depositThread.join();
    }
}
