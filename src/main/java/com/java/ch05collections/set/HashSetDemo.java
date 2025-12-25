package com.java.ch05collections.set;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Demonstrates HashSet (unique elements, no guaranteed iteration order) using Inventory SKUs.
 *
 * Interview notes:
 * - Backed by a HashMap (elements are stored as keys with a shared dummy value object).
 * - O(1) average add/remove/contains; allows one null; does NOT guarantee order.
 * - Uniqueness depends on hashCode() and equals().
 */
public class HashSetDemo {

    public static void main(String[] args) {
        Set<String> activeSkus = new HashSet<>();
        activeSkus.add("SKU-LAPTOP");
        activeSkus.add("SKU-MOUSE");
        activeSkus.add("SKU-LAPTOP"); // duplicate ignored
        activeSkus.add("SKU-KEYBOARD");

        System.out.println("Initial unique SKUs (size=" + activeSkus.size() + "): " + activeSkus);

        // Remove single element.
        activeSkus.remove("SKU-MOUSE");
        System.out.println("After remove(SKU-MOUSE): " + activeSkus);

        // Add and remove a batch of SKUs.
        Set<String> promoSkus = new HashSet<>(Arrays.asList("SKU-MONITOR", "SKU-DOCK"));
        activeSkus.addAll(promoSkus);
        System.out.println("After addAll(promoSkus): " + activeSkus);

        activeSkus.removeAll(promoSkus);
        System.out.println("After removeAll(promoSkus): " + activeSkus);

        // Remove matching elements via Java 8 Predicate.
        activeSkus.removeIf(sku -> sku.startsWith("SKU-K"));
        System.out.println("After removeIf(SKU-K*): " + activeSkus);
    }
}
