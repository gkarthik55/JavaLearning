package com.java.ch05collections.list;

import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates ArrayList CRUD operations using the Order Management domain.
 *
 * Interview notes:
 * - Backed by a resizable array: O(1) random access via get(index), amortized O(1) append,
 *   O(n) insert/delete in the middle due to shifting elements.
 * - Allows duplicates and null; preserves insertion order; NOT thread-safe.
 */
public class ArrayListDemo {

    public static void main(String[] args) {
        List<String> orderIds = new ArrayList<>();
        orderIds.add("ORD-101");
        orderIds.add("ORD-102");
        orderIds.add("ORD-101"); // duplicates allowed
        orderIds.add("ORD-103");

        // Insert at index 0 (shifts existing elements right).
        orderIds.add(0, "ORD-100");
        System.out.println("Initial orders: " + orderIds);

        // Copy all elements into a separate ArrayList.
        List<String> orderCopy = new ArrayList<>(orderIds);
        orderCopy.add("ORD-104");
        System.out.println("Copied orders:  " + orderCopy);

        // Remove first matching object.
        orderCopy.remove("ORD-102");
        System.out.println("After remove(\"ORD-102\"): " + orderCopy);

        // Remove by index.
        orderCopy.remove(0);
        System.out.println("After remove(0):          " + orderCopy);

        // Remove all matching elements using Java 8 removeIf().
        orderCopy.removeIf(id -> id.equals("ORD-101"));
        System.out.println("After removeIf(ORD-101):  " + orderCopy);
    }
}
