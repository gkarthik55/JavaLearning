package com.java.ch05collections.map;

import java.util.Hashtable;
import java.util.Map;

/**
 * Demonstrates legacy synchronized Hashtable using the Employee Management domain.
 *
 * Interview comparison (Hashtable vs. HashMap vs. ConcurrentHashMap):
 * - Hashtable: synchronized (whole-table lock), rejects BOTH null keys and null values.
 * - HashMap: NOT synchronized, allows one null key and multiple null values.
 * - ConcurrentHashMap: modern thread-safe alternative (fine-grained locking/CAS), rejects null keys/values.
 */
public class HashtableDemo {

    public static void main(String[] args) {
        Map<Integer, String> employees = new Hashtable<>();
        employees.put(101, "Arun");
        employees.put(102, "Priya");
        employees.put(103, "Ravi");
        employees.put(104, "Neha");

        System.out.println("Employees (Hashtable): " + employees);

        // Neither null keys nor null values are allowed.
        try {
            employees.put(null, "Unknown");
        } catch (NullPointerException e) {
            System.out.println("Hashtable rejected null key (NullPointerException).");
        }

        try {
            employees.put(105, null);
        } catch (NullPointerException e) {
            System.out.println("Hashtable rejected null value (NullPointerException).");
        }
    }
}
