package com.java.ch05collections.set;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Demonstrates LinkedHashSet (unique elements preserving insertion order)
 * using Notification channel subscriptions.
 *
 * Interview comparison:
 * - HashSet:       O(1) average, NO order guarantee.
 * - LinkedHashSet: O(1) average, preserves INSERTION order (hash table + doubly-linked list).
 * - TreeSet:       O(log n), sorted order (Red-Black tree), does NOT allow null.
 */
public class LinkedHashSetDemo {

    public static void main(String[] args) {
        Set<String> channels = new LinkedHashSet<>();
        channels.add("EMAIL");
        channels.add("SMS");
        channels.add("EMAIL"); // duplicate ignored; original position retained
        channels.add("PUSH");

        System.out.println("Insertion-ordered channels: " + channels);

        channels.remove("SMS");
        System.out.println("After remove(SMS): " + channels);

        Set<String> fallbackChannels = new LinkedHashSet<>(Arrays.asList("WHATSAPP", "VOICE"));
        channels.addAll(fallbackChannels);
        System.out.println("After addAll(fallback): " + channels);

        channels.removeAll(fallbackChannels);
        System.out.println("After removeAll(fallback): " + channels);

        channels.removeIf(channel -> channel.equals("PUSH"));
        System.out.println("After removeIf(PUSH): " + channels);
    }
}
