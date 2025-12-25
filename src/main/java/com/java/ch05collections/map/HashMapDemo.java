package com.java.ch05collections.map;

import java.util.HashMap;
import java.util.Map;

/**
 * Demonstrates core HashMap operations using the Employee Management domain.
 *
 * Interview notes:
 * - O(1) average get/put; NOT thread-safe; no iteration order guarantee.
 * - Allows one null key and multiple null values.
 * - Keys must properly implement hashCode() and equals(); in Java 8+, a bucket converts
 *   from a linked list to a balanced tree when it holds >= 8 entries (and table size >= 64).
 */
public class HashMapDemo {

    public static void main(String[] args) {
        Map<Integer, String> employees = new HashMap<>();
        System.out.println("Initial map: " + employees);

        employees.put(101, "Arun");
        employees.put(102, "Priya");
        employees.put(103, "Ravi");

        System.out.println("\nAfter put():");
        for (Map.Entry<Integer, String> entry : employees.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // putIfAbsent inserts only when the key is missing (or mapped to null).
        employees.putIfAbsent(103, "ShouldNotOverwrite");
        employees.putIfAbsent(104, "Neha");
        System.out.println("\nAfter putIfAbsent(): " + employees);

        // Merge maps with putAll().
        Map<Integer, String> allEmployees = new HashMap<>();
        allEmployees.put(105, "Karthik");
        allEmployees.putAll(employees);
        System.out.println("After putAll():      " + allEmployees);

        // getOrDefault avoids null checks on missing keys.
        System.out.println("Lookup 999: " + allEmployees.getOrDefault(999, "Not Found"));
    }
}
