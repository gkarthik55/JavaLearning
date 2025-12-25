package com.java.ch08multithreading;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/**
 * Demonstrates a fixed thread pool for order processing: task submission, results and shutdown.
 *
 * Interview rules:
 * - A pool reuses a fixed number of threads instead of creating one thread per task.
 * - execute(Runnable) returns nothing; submit(Callable) returns a Future that gives the result.
 * - Always shutdown(); then awaitTermination() to wait for running tasks (do not busy-wait on isTerminated()).
 * - In production prefer a ThreadPoolExecutor with a bounded queue over unbounded Executors factories.
 */
public class ThreadPoolDemo {

    static class OrderProcessorTask implements Runnable {
        private final String orderId;

        OrderProcessorTask(String orderId) {
            this.orderId = orderId;
        }

        @Override
        public void run() {
            System.out.println(Thread.currentThread().getName() + " start " + orderId);
            try {
                Thread.sleep(300); // simulates processing time
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            System.out.println(Thread.currentThread().getName() + " end   " + orderId);
        }
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Runnable tasks: six orders share three threads.
        for (int i = 101; i <= 106; i++) {
            executor.execute(new OrderProcessorTask("ORD-" + i));
        }

        // Callable task: returns a result through a Future.
        Callable<Integer> itemCounter = () -> 7;
        Future<Integer> itemCount = executor.submit(itemCounter);

        executor.shutdown(); // no new tasks; submitted tasks still run
        if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
            executor.shutdownNow();
        }

        System.out.println("Items in ORD-107: " + itemCount.get());
        System.out.println("Pool terminated: " + executor.isTerminated());
    }
}
