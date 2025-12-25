package com.java.ch03strings;

/**
 * Demonstrates StringBuffer: a mutable, synchronized (thread-safe) character sequence.
 *
 * Interview comparison:
 * - String: immutable; every modification creates a new object.
 * - StringBuilder: mutable, not synchronized (faster; preferred in single-threaded code).
 * - StringBuffer: mutable, synchronized (thread-safe; slight synchronization overhead).
 */
public class StringBufferDemo {

    public static void main(String[] args) {
        // Default constructor reserves capacity for 16 characters.
        StringBuffer emptyBuffer = new StringBuffer();
        System.out.println("Default capacity: " + emptyBuffer.capacity()); // 16

        // Explicit initial capacity.
        StringBuffer sizedBuffer = new StringBuffer(20);
        System.out.println("Explicit capacity: " + sizedBuffer.capacity()); // 20

        // String constructor allocates string.length() + 16 characters.
        // When exceeded, capacity grows to (oldCapacity * 2) + 2.
        StringBuffer orderBuffer = new StringBuffer("Order Summary");
        System.out.println("Initial text: " + orderBuffer);
        System.out.println("Length: " + orderBuffer.length());     // 13
        System.out.println("Capacity: " + orderBuffer.capacity()); // 29

        // append() adds text or primitives at the end.
        orderBuffer.append(" - Items: ");
        orderBuffer.append(3);
        System.out.println("After append: " + orderBuffer);

        // reverse() reverses characters in place.
        StringBuffer code = new StringBuffer("ORDER123");
        code.reverse();
        System.out.println("Reversed: " + code);
        code.reverse();
        System.out.println("Restored: " + code);

        // delete(start, end) removes characters from start (inclusive) to end (exclusive).
        StringBuffer text = new StringBuffer("OrderPayments");
        System.out.println("Before delete: " + text);
        text.delete(0, 5); // removes "Order" -> "Payments"
        System.out.println("After delete(0, 5): " + text);

        // deleteCharAt(index) uses 0-based indexing (index 7 is the 8th character, 's').
        text.deleteCharAt(7);
        System.out.println("After deleteCharAt(7): " + text); // "Payment"

        // replace(start, end, str) replaces characters in [start, end).
        StringBuffer status = new StringBuffer("OrderPending");
        status.replace(5, 12, "Completed");
        System.out.println("After replace: " + status); // "OrderCompleted"
    }
}
