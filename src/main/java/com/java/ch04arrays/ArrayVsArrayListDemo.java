package com.java.ch04arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Compares fixed-size arrays with dynamic ArrayList using Order Management IDs.
 *
 * Key interview differences:
 * - Size:      array is fixed at creation (length); ArrayList grows dynamically (size()).
 * - Types:     array supports primitives and objects; ArrayList stores objects only (autoboxing).
 * - API:       array uses [] access; ArrayList provides add(), get(), remove(), contains().
 */
public class ArrayVsArrayListDemo {

    public static void main(String[] args) {
        // 1. Fixed-size primitive array.
        int[] fixedOrderIds = new int[5];
        fixedOrderIds[0] = 101;
        fixedOrderIds[1] = 102;
        fixedOrderIds[2] = 103;
        fixedOrderIds[3] = 104;
        fixedOrderIds[4] = 105;

        System.out.println("Array (fixed size=" + fixedOrderIds.length + "): "
                + Arrays.toString(fixedOrderIds));

        // 2. Dynamic ArrayList of boxed Integer values.
        List<Integer> dynamicOrderIds = new ArrayList<>();
        dynamicOrderIds.add(201);
        dynamicOrderIds.add(202);
        dynamicOrderIds.add(203);
        dynamicOrderIds.add(204); // grows automatically without manual resizing
        dynamicOrderIds.remove(Integer.valueOf(202));

        System.out.println("ArrayList (dynamic size=" + dynamicOrderIds.size() + "): "
                + dynamicOrderIds);
    }
}
