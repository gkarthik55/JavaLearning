package com.java.ch08multithreading;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;

/**
 * Demonstrates synchronized method vs synchronized block using Inventory Management stock reservation.
 *
 * Interview rules:
 * - Both use a monitor lock. A synchronized instance method locks 'this'; a block locks the object you choose.
 * - Check-then-act (is stock available? then reduce it) must be inside ONE lock, or two threads can both pass the check.
 * - A block can keep the locked section small. A private lock object stops outside code from locking on 'this'.
 * - Synchronized is per object: threads using different InventoryService objects do not block each other.
 */
public class SynchronizedMethodAndBlockDemo {

    static class InventoryService {
        private final Object stockLock = new Object();
        private int availableStock;

        InventoryService(int availableStock) {
            this.availableStock = availableStock;
        }

        // Synchronized method: the whole method is the critical section (locks 'this').
        synchronized boolean reserveStock(int quantity) {
            if (availableStock < quantity) {
                return false;
            }
            availableStock -= quantity;
            return true;
        }

        // Synchronized block: locks only the check-and-update on a private lock object.
        boolean reserveStockUsingBlock(int quantity) {
            synchronized (stockLock) {
                if (availableStock < quantity) {
                    return false;
                }
                availableStock -= quantity;
                return true;
            }
        }

        // Called only after join(), which guarantees the latest value is visible.
        int getAvailableStock() {
            return availableStock;
        }
    }

    // Ten customers each try to reserve one unit. Returns how many succeeded.
    static int runTenCustomers(InventoryService service, Predicate<InventoryService> reservation)
            throws InterruptedException {
        AtomicInteger successCount = new AtomicInteger();
        Thread[] customers = new Thread[10];

        for (int i = 0; i < customers.length; i++) {
            customers[i] = new Thread(() -> {
                if (reservation.test(service)) {
                    successCount.incrementAndGet();
                }
            });
            customers[i].start();
        }
        for (Thread customer : customers) {
            customer.join();
        }
        return successCount.get();
    }

    public static void main(String[] args) throws InterruptedException {
        // Only five units exist, so exactly five of ten customers should succeed.
        InventoryService methodService = new InventoryService(5);
        int methodSuccess = runTenCustomers(methodService, service -> service.reserveStock(1));
        System.out.println("Synchronized method -> reserved: " + methodSuccess
                + ", stock left: " + methodService.getAvailableStock());

        InventoryService blockService = new InventoryService(5);
        int blockSuccess = runTenCustomers(blockService, service -> service.reserveStockUsingBlock(1));
        System.out.println("Synchronized block  -> reserved: " + blockSuccess
                + ", stock left: " + blockService.getAvailableStock());
    }
}
