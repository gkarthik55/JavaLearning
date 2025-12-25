package com.java.ch05collections.map;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Demonstrates common interview approaches for sorting a HashMap using Employee salaries:
 * 1. Sort by key using TreeMap (O(n log n)).
 * 2. Sort by key using a separate ArrayList of keys.
 * 3. Sort by value into a LinkedHashMap to preserve the sorted order.
 */
public class SortingHashMapDemo {

    public static void main(String[] args) {
        Map<String, Integer> employeeSalaries = new HashMap<>();
        employeeSalaries.put("Ravi", 72000);
        employeeSalaries.put("Arun", 85000);
        employeeSalaries.put("Priya", 95000);
        employeeSalaries.put("Neha", 78000);
        employeeSalaries.put("Deepak", 68000);

        // 1. Sort by key using TreeMap (natural alphabetical order).
        Map<String, Integer> sortedByKeyTree = new TreeMap<>(employeeSalaries);
        System.out.println("Sorted by key (TreeMap):   " + sortedByKeyTree);

        // 2. Sort by key using a sorted ArrayList of keys.
        List<String> sortedKeys = new ArrayList<>(employeeSalaries.keySet());
        Collections.sort(sortedKeys);
        System.out.println("\nSorted by key (ArrayList):");
        for (String name : sortedKeys) {
            System.out.println(name + " -> " + employeeSalaries.get(name));
        }

        // 3. Sort by value (salary descending) and store in LinkedHashMap to keep order.
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(employeeSalaries.entrySet());
        entries.sort(Map.Entry.<String, Integer>comparingByValue().reversed());

        Map<String, Integer> sortedBySalaryDesc = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entry : entries) {
            sortedBySalaryDesc.put(entry.getKey(), entry.getValue());
        }
        System.out.println("\nSorted by salary desc (LinkedHashMap): " + sortedBySalaryDesc);
    }
}
