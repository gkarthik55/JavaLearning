package com.java.ch04arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/**
 * Demonstrates why removing directly from an ArrayList during a for-each loop throws
 * ConcurrentModificationException, and shows two safe alternatives using Inventory Management SKUs.
 *
 * Interview note: ArrayList iterators are fail-fast. They track structural modifications via
 * modCount vs. expectedModCount and throw ConcurrentModificationException on mismatch
 * (best-effort, not a concurrency guarantee).
 */
public class ConcurrentModificationDemo {

    public static void main(String[] args) {
        List<String> initialSkus = Arrays.asList(
                "LEGACY-CABLE", "LEGACY-ADAPTER", "LAPTOP-PRO", "WIRELESS-MOUSE", "LEGACY-CHARGER"
        );

        // 1. Unsafe: calling list.remove() inside an enhanced for-each loop triggers fail-fast CME.
        List<String> unsafeList = new ArrayList<>(initialSkus);
        System.out.println("Initial SKUs: " + unsafeList);
        try {
            for (String sku : unsafeList) {
                if (sku.startsWith("LEGACY-")) {
                    unsafeList.remove(sku);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Caught ConcurrentModificationException when removing in for-each loop.");
        }

        // 2. Safe (classic): use Iterator.remove(), which updates expectedModCount safely.
        List<String> iteratorList = new ArrayList<>(initialSkus);
        Iterator<String> iterator = iteratorList.iterator();
        while (iterator.hasNext()) {
            String sku = iterator.next();
            if (sku.startsWith("LEGACY-")) {
                iterator.remove();
            }
        }
        System.out.println("After Iterator.remove(): " + iteratorList);

        // 3. Safe (Java 8+ idiomatic): Collection.removeIf() with a Predicate lambda.
        List<String> removeIfList = new ArrayList<>(initialSkus);
        removeIfList.removeIf(sku -> sku.startsWith("LEGACY-"));
        System.out.println("After removeIf():        " + removeIfList);
    }
}
