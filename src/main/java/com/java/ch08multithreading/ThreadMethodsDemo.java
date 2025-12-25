package com.java.ch08multithreading;

/**
 * Demonstrates common Thread methods and the thread life cycle using an order-processing worker:
 * setName/getName, setPriority, setDaemon, getState, isAlive, sleep, interrupt, join.
 *
 * Interview rules:
 * - Life cycle: NEW -> RUNNABLE -> (BLOCKED / WAITING / TIMED_WAITING) -> TERMINATED.
 * - Priority is only a hint to the scheduler; do not rely on it for correctness.
 * - A daemon thread does not keep the JVM alive; set it before start().
 * - interrupt() asks a thread to stop. A sleeping thread gets InterruptedException; restore the flag
 *   with Thread.currentThread().interrupt() if you cannot handle it.
 */
public class ThreadMethodsDemo {

    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            try {
                Thread.sleep(5000); // simulates a long-running order task
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " was interrupted");
                Thread.currentThread().interrupt();
            }
        });

        worker.setName("order-worker");
        worker.setPriority(Thread.MAX_PRIORITY);
        worker.setDaemon(false);

        System.out.println("Name: " + worker.getName());
        System.out.println("Priority: " + worker.getPriority());
        System.out.println("Before start -> state: " + worker.getState() + ", alive: " + worker.isAlive());

        worker.start();
        Thread.sleep(200); // let the worker reach sleep()
        System.out.println("While sleeping -> state: " + worker.getState() + ", alive: " + worker.isAlive());

        worker.interrupt();
        worker.join();
        System.out.println("After join -> state: " + worker.getState() + ", alive: " + worker.isAlive());
    }
}
