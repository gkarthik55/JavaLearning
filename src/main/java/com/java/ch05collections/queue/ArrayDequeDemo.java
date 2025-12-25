package com.java.ch05collections.queue;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Demonstrates ArrayDeque (double-ended queue) using Support Ticket routing.
 *
 * Interview notes:
 * - Backed by a resizable circular array; O(1) amortized add/remove at both ends.
 * - Preferred over legacy Stack (for LIFO) and LinkedList (for FIFO) in single-threaded code.
 * - Does NOT allow null elements (null is reserved as the sentinel return value of poll()).
 */
public class ArrayDequeDemo {

    public static void main(String[] args) {
        Deque<String> ticketDeque = new ArrayDeque<>();

        // FIFO queue operations.
        ticketDeque.addLast("TKT-101");
        ticketDeque.addLast("TKT-102");
        ticketDeque.addFirst("TKT-URGENT"); // jump to the front
        System.out.println("Deque state: " + ticketDeque);

        System.out.println("peekFirst(): " + ticketDeque.peekFirst());
        System.out.println("peekLast():  " + ticketDeque.peekLast());

        System.out.println("pollFirst(): " + ticketDeque.pollFirst());
        System.out.println("pollLast():  " + ticketDeque.pollLast());
        System.out.println("Remaining:   " + ticketDeque);
    }
}
