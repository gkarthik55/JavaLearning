package com.java.ch04arrays;

import java.util.Arrays;

/**
 * Demonstrates a multidimensional jagged array (an array of arrays with varying row lengths)
 * using Order Management batch item quantities.
 *
 * Interview note: Java does not have true rectangular 2D arrays; each row is an independent array.
 * Use Arrays.deepToString() (not Arrays.toString()) to print nested array values.
 */
public class JaggedArrayDemo {

    public static void main(String[] args) {
        int[][] orderQuantitiesByBatch = {
                {4, 2, 3},
                {1, 3, 9, 5},
                {7, 2}
        };

        System.out.println("Jagged array via nested loops:");
        for (int batch = 0; batch < orderQuantitiesByBatch.length; batch++) {
            System.out.print("Batch " + (batch + 1) + ":");
            for (int item = 0; item < orderQuantitiesByBatch[batch].length; item++) {
                System.out.print(" " + orderQuantitiesByBatch[batch][item]);
            }
            System.out.println();
        }

        System.out.println("Arrays.deepToString(): " + Arrays.deepToString(orderQuantitiesByBatch));
    }
}
