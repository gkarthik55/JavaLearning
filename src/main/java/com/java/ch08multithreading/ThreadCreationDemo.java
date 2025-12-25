package com.java.ch08multithreading;

/**
 * Demonstrates the ways to create a thread using Order Management:
 * 1. extend Thread
 * 2. implement Runnable
 * 3. Runnable as a lambda (Java 8)
 *
 * Interview rules:
 * - start() creates a new thread and calls run() on it; calling run() directly runs on the caller's thread.
 * - Prefer Runnable: the task is separate from the thread, and the class can still extend another class.
 * - join() makes the calling thread wait until the target thread finishes.
 */
public class ThreadCreationDemo {

    static class OrderProcessorThread extends Thread {
        private final String orderId;

        OrderProcessorThread(String orderId) {
            this.orderId = orderId;
        }

        @Override
        public void run() {
            System.out.println("Processing " + orderId + " on " + Thread.currentThread().getName());
        }
    }

    static class OrderProcessorTask implements Runnable {
        private final String orderId;

        OrderProcessorTask(String orderId) {
            this.orderId = orderId;
        }

        @Override
        public void run() {
            System.out.println("Processing " + orderId + " on " + Thread.currentThread().getName());
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Main thread: " + Thread.currentThread().getName());

        // 1. Extend Thread.
        Thread threadSubclass = new OrderProcessorThread("ORD-101");
        threadSubclass.start();
        threadSubclass.join();

        // 2. Implement Runnable and pass it to a Thread.
        Thread runnableThread = new Thread(new OrderProcessorTask("ORD-102"), "runnable-worker");
        runnableThread.start();
        runnableThread.join();

        // 3. Lambda: Runnable has a single abstract method.
        Thread lambdaThread = new Thread(
                () -> System.out.println("Processing ORD-103 on " + Thread.currentThread().getName()),
                "lambda-worker");
        lambdaThread.start();
        lambdaThread.join();

        // run() called directly does NOT create a thread.
        System.out.println("\nCalling run() directly:");
        new OrderProcessorTask("ORD-104").run();

        System.out.println("All orders processed");
    }
}
