package com.java.ch05collections.queue;

import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Demonstrates PriorityQueue (min-heap) using Support Ticket priority codes.
 *
 * Interview notes:
 * - Natural order puts the SMALLEST element at the head (P1 before P2 before P3).
 * - Iterating a PriorityQueue does NOT guarantee sorted order; use poll()/remove()
 *   to retrieve elements in priority order.
 * - Throws vs. returns null when empty:
 *   element() / remove() throw NoSuchElementException; peek() / poll() return null.
 * - Does NOT allow null elements.
 */
public class PriorityQueueDemo {

    public static void main(String[] args) {
        Queue<String> ticketPriorities = new PriorityQueue<>();
        ticketPriorities.add("P3-General");
        ticketPriorities.add("P1-Critical");
        ticketPriorities.add("P2-High");
        ticketPriorities.add("P1-Outage");

        System.out.println("Head via element(): " + ticketPriorities.element());
        System.out.println("Head via peek():    " + ticketPriorities.peek());

        // Drain via poll() to guarantee priority order.
        System.out.println("\nProcessing tickets in priority order (poll):");
        while (!ticketPriorities.isEmpty()) {
            System.out.println("Handled: " + ticketPriorities.poll());
        }

        // Empty queue returns null with peek()/poll().
        System.out.println("poll() on empty queue: " + ticketPriorities.poll());
    }
}
