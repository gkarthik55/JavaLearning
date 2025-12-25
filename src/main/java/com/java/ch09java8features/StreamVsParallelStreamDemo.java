package com.java.ch09java8features;

import java.util.Arrays;
import java.util.List;

/**
 * Compares Collection.forEach(), sequential stream(), and parallelStream() using Order IDs.
 *
 * Interview notes:
 * - A stream does NOT store data; it processes elements through a pipeline.
 * - parallelStream() splits work across the common ForkJoinPool, so forEach() does NOT
 *   guarantee encounter order (use forEachOrdered() if order matters).
 * - Avoid parallel streams for small datasets or blocking I/O; thread overhead can hurt performance.
 */
public class StreamVsParallelStreamDemo {

    public static void main(String[] args) {
        List<String> orderIds = Arrays.asList("ORD-101", "ORD-102", "ORD-103", "ORD-104", "ORD-105");

        System.out.println("Collection.forEach():");
        orderIds.forEach(System.out::println);

        System.out.println("\nSequential stream().forEach():");
        orderIds.stream().forEach(System.out::println);

        System.out.println("\nparallelStream().forEach() (order not guaranteed):");
        orderIds.parallelStream().forEach(id ->
                System.out.println(id + " [" + Thread.currentThread().getName() + "]"));

        System.out.println("\nparallelStream().forEachOrdered() (preserves order):");
        orderIds.parallelStream().forEachOrdered(System.out::println);
    }
}
