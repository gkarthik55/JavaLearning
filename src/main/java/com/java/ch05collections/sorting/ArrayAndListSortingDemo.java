package com.java.ch05collections.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Demonstrates sorting arrays and lists using Arrays.sort() and Collections.sort().
 *
 * Interview notes:
 * - Collection is an interface; Collections is a utility class with static helper methods.
 * - Arrays.sort(primitive[]) uses Dual-Pivot Quicksort; Object[] / List sorting uses TimSort (stable).
 */
public class ArrayAndListSortingDemo {

    public static void main(String[] args) {
        // 1. Sort primitive array in ascending order.
        int[] orderAmounts = {560, 250, 130, 870, 660, 460};
        System.out.println("Original int[]: " + Arrays.toString(orderAmounts));
        Arrays.sort(orderAmounts);
        System.out.println("Sorted int[] (asc): " + Arrays.toString(orderAmounts));

        // 2. Sort a List of service names in ascending and reversed order.
        List<String> services = new ArrayList<>(Arrays.asList(
                "Payments", "Billing", "Orders", "Inventory", "Claims", "Audit", "Alerts", "Reporting"
        ));
        Collections.sort(services);
        System.out.println("List after Collections.sort() (asc): " + services);

        Collections.reverse(services);
        System.out.println("List after Collections.reverse(): " + services);

        // 3. Sort wrapper array in descending order.
        // Collections.reverseOrder() requires an object array (Integer[]), not primitive int[].
        Integer[] priorities = {13, 7, 6, 45, 21, 9, 2, 100};
        Arrays.sort(priorities, Collections.reverseOrder());
        System.out.println("Sorted Integer[] (desc): " + Arrays.toString(priorities));

        // 4. Sort a List directly in descending order.
        List<String> servicesDesc = new ArrayList<>(Arrays.asList(
                "Payments", "Billing", "Orders", "Inventory", "Claims", "Audit", "Alerts", "Reporting"
        ));
        Collections.sort(servicesDesc, Collections.reverseOrder());
        System.out.println("List after Collections.sort(reverseOrder): " + servicesDesc);

        // 5. Sort a subarray: fromIndex (1) is inclusive, toIndex (5) is exclusive (indices 1..4).
        int[] partial = {13, 7, 6, 45, 21, 9, 2, 100};
        Arrays.sort(partial, 1, 5);
        System.out.println("Subarray sorted [1, 5): " + Arrays.toString(partial));
    }
}
