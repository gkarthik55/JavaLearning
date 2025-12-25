package com.java.ch05collections.list;

import java.util.List;
import java.util.Vector;

/**
 * Demonstrates Vector (legacy synchronized List) using Payment channel names.
 *
 * Interview comparison (Vector vs. ArrayList):
 * - Vector is synchronized (every method locks); ArrayList is NOT synchronized (faster).
 * - When exceeded, Vector doubles capacity by default (100% growth); ArrayList grows by 50%.
 * - For thread-safe lists in modern Java, prefer CopyOnWriteArrayList or Collections.synchronizedList().
 */
public class VectorDemo {

    public static void main(String[] args) {
        List<String> paymentChannels = new Vector<>();
        paymentChannels.add("UPI");
        paymentChannels.add("CARD");
        paymentChannels.add("UPI"); // duplicates allowed
        paymentChannels.add("NET_BANKING");

        System.out.println("Payment channels (Vector): " + paymentChannels);
    }
}
