package com.java.ch05collections.list;

import java.util.Arrays;
import java.util.LinkedList;

/**
 * Demonstrates LinkedList (List + Deque) operations using the Support Ticket Management domain.
 *
 * Interview notes:
 * - Doubly-linked list: O(1) insert/remove at head or tail (addFirst, removeLast),
 *   O(n) random access via get(index) because traversal starts from head or tail.
 * - Higher per-element memory overhead than ArrayList (prev/next node pointers).
 */
public class LinkedListDemo {

    public static void main(String[] args) {
        LinkedList<String> ticketQueue = new LinkedList<>();
        ticketQueue.add("TKT-101");
        ticketQueue.add("TKT-102");
        ticketQueue.add("TKT-103");

        // Insert urgent ticket at the front in O(1).
        ticketQueue.addFirst("TKT-URGENT-01");
        System.out.println("Initial tickets: " + ticketQueue);

        // Append a batch of incoming tickets.
        ticketQueue.addAll(Arrays.asList("TKT-104", "TKT-105"));
        System.out.println("After addAll():  " + ticketQueue);

        // Remove first and last tickets.
        String firstRemoved = ticketQueue.removeFirst();
        String lastRemoved = ticketQueue.removeLast();
        System.out.println("Removed first=" + firstRemoved + ", last=" + lastRemoved);
        System.out.println("Remaining tickets: " + ticketQueue);
    }
}
