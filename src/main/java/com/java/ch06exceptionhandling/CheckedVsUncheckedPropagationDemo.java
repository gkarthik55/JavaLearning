package com.java.ch06exceptionhandling;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Demonstrates exception propagation, throw vs. throws, and checked vs. unchecked exceptions
 * using the Order Management domain.
 *
 * Key interview clarifications:
 * - throw actually raises an exception object; throws declares exceptions a method may propagate.
 * - Unchecked exceptions (RuntimeException) propagate automatically up the call stack.
 * - Checked exceptions (e.g., IOException) DO propagate up the call stack, but EVERY intermediate
 *   method must explicitly declare them with throws (or catch them).
 */
public class CheckedVsUncheckedPropagationDemo {

    // Unchecked propagation: no throws declaration required.
    private static void validateQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive, got: " + quantity);
        }
    }

    private static void prepareOrder(int quantity) {
        validateQuantity(quantity);
    }

    // Checked propagation: every intermediate method must declare throws IOException.
    private static void writeReceipt(Path receiptPath, String content) throws IOException {
        try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(receiptPath, StandardCharsets.UTF_8))) {
            writer.println(content);
        }
    }

    private static void persistOrderReceipt(Path receiptPath, String content) throws IOException {
        writeReceipt(receiptPath, content);
    }

    public static void main(String[] args) {
        // 1. Unchecked exception propagated from validateQuantity -> prepareOrder -> main.
        try {
            prepareOrder(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Unchecked exception caught: " + e.getMessage());
        }

        // 2. Checked exception propagated from writeReceipt -> persistOrderReceipt -> main.
        Path tempReceipt = null;
        try {
            tempReceipt = Files.createTempFile("order-receipt-", ".txt");
            persistOrderReceipt(tempReceipt, "Order ORD-101 | Amount: 1200.00");
            System.out.println("Receipt saved: " + Files.readAllLines(tempReceipt, StandardCharsets.UTF_8).get(0));
        } catch (IOException e) {
            System.out.println("Checked exception caught: " + e.getMessage());
        } finally {
            if (tempReceipt != null) {
                try {
                    Files.deleteIfExists(tempReceipt);
                } catch (IOException ignored) {
                    // Best-effort temp file cleanup.
                }
            }
        }
    }
}
