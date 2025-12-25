package com.java.ch11datastructures.searchingandsorting;

import java.util.Arrays;

/**
 * Demonstrates iterative binary search using a sorted list of Order Management order IDs.
 *
 * Interview rules:
 * - The array MUST already be sorted. Each step halves the search range: O(log n) time, O(1) space.
 * - Compute the middle as low + (high - low) / 2; (low + high) / 2 can overflow int for very large arrays.
 * - In production use Arrays.binarySearch(); it returns -(insertionPoint) - 1 when the key is missing.
 */
public class BinarySearchDemo {

    // Returns the index of orderId, or -1 when it is not present.
    static int findOrderIndex(int[] sortedOrderIds, int orderId) {
        int low = 0;
        int high = sortedOrderIds.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (sortedOrderIds[mid] == orderId) {
                return mid;
            }
            if (sortedOrderIds[mid] < orderId) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] sortedOrderIds = {101, 105, 110, 120, 150};

        System.out.println("Index of 120: " + findOrderIndex(sortedOrderIds, 120));
        System.out.println("Index of 130: " + findOrderIndex(sortedOrderIds, 130));

        System.out.println("Arrays.binarySearch(120): " + Arrays.binarySearch(sortedOrderIds, 120));
        System.out.println("Arrays.binarySearch(130): " + Arrays.binarySearch(sortedOrderIds, 130)
                + " (-(insertion point 4) - 1)");
    }
}
