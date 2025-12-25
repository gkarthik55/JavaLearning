package com.java.ch08multithreading;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Demonstrates a race condition on a shared "processed orders" counter and two fixes.
 *
 * Interview rules:
 * - count++ is three steps (read, add, write), so concurrent threads can overwrite each other's update.
 * - synchronized gives mutual exclusion and visibility; AtomicInteger does the same for a single variable
 *   using lock-free compare-and-set.
 * - Atomic classes protect one variable; they do not make multi-step business operations atomic.
 */
public class RaceConditionDemo {

    private static final int THREADS = 4;
    private static final int ORDERS_PER_THREAD = 10000;

    static class UnsafeCounter {
        private int count;

        void increment() {
            count++;
        }

        int get() {
            return count;
        }
    }

    static class SynchronizedCounter {
        private int count;

        synchronized void increment() {
            count++;
        }

        synchronized int get() {
            return count;
        }
    }

    // Runs the same task on several threads and waits for all of them.
    static void runConcurrently(Runnable task) throws InterruptedException {
        Thread[] workers = new Thread[THREADS];
        for (int i = 0; i < THREADS; i++) {
            workers[i] = new Thread(task);
            workers[i].start();
        }
        for (Thread worker : workers) {
            worker.join();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        int expected = THREADS * ORDERS_PER_THREAD;

        UnsafeCounter unsafeCounter = new UnsafeCounter();
        runConcurrently(() -> {
            for (int i = 0; i < ORDERS_PER_THREAD; i++) {
                unsafeCounter.increment();
            }
        });

        SynchronizedCounter synchronizedCounter = new SynchronizedCounter();
        runConcurrently(() -> {
            for (int i = 0; i < ORDERS_PER_THREAD; i++) {
                synchronizedCounter.increment();
            }
        });

        AtomicInteger atomicCounter = new AtomicInteger();
        runConcurrently(() -> {
            for (int i = 0; i < ORDERS_PER_THREAD; i++) {
                atomicCounter.incrementAndGet();
            }
        });

        System.out.println("Expected:     " + expected);
        System.out.println("Unsafe:       " + unsafeCounter.get() + " (usually less than expected)");
        System.out.println("Synchronized: " + synchronizedCounter.get());
        System.out.println("Atomic:       " + atomicCounter.get());
    }
}
