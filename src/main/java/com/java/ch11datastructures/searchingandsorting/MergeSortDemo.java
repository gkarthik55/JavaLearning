package com.java.ch11datastructures.searchingandsorting;

import java.util.Arrays;

/**
 * Demonstrates merge sort (divide and conquer) on Order Management order amounts.
 *
 * Interview rules:
 * - Split the array in half, sort each half recursively, then merge the two sorted halves.
 * - Time: O(n log n) in best, average and worst case. Extra space: O(n) for the temporary array.
 * - Stable: equal values keep their original order (the merge uses <=). Arrays.sort(Object[]) uses TimSort,
 *   a merge sort variant.
 */
public class MergeSortDemo {

    static void mergeSort(int[] values) {
        mergeSort(values, new int[values.length], 0, values.length - 1);
    }

    private static void mergeSort(int[] values, int[] temp, int low, int high) {
        if (low >= high) {
            return;
        }
        int mid = low + (high - low) / 2;
        mergeSort(values, temp, low, mid);
        mergeSort(values, temp, mid + 1, high);
        merge(values, temp, low, mid, high);
    }

    private static void merge(int[] values, int[] temp, int low, int mid, int high) {
        System.arraycopy(values, low, temp, low, high - low + 1);

        int left = low;
        int right = mid + 1;
        int target = low;

        while (left <= mid && right <= high) {
            if (temp[left] <= temp[right]) {
                values[target++] = temp[left++];
            } else {
                values[target++] = temp[right++];
            }
        }
        // Any remaining left-half elements; right-half leftovers are already in place.
        while (left <= mid) {
            values[target++] = temp[left++];
        }
    }

    public static void main(String[] args) {
        int[] orderAmounts = {900, 230, 1010, 450, 650, 230, 670, 890, 340, 230};
        System.out.println("Before: " + Arrays.toString(orderAmounts));

        mergeSort(orderAmounts);
        System.out.println("After:  " + Arrays.toString(orderAmounts));
    }
}
