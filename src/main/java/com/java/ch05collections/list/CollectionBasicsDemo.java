package com.java.ch05collections.list;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/**
 * Demonstrates the root Collection interface and Iterator traversal using Order Management amounts.
 *
 * Interview note:
 * Collection is the root interface for List, Set, and Queue (Map does NOT extend Collection).
 * Collections (plural) is a utility class with static methods like sort(), reverse(), and unmodifiableList().
 */
public class CollectionBasicsDemo {

    public static void main(String[] args) {
        Collection<Integer> orderAmounts = new ArrayList<>();
        orderAmounts.add(450);
        orderAmounts.add(800);
        orderAmounts.add(200);

        System.out.println("Order count: " + orderAmounts.size());
        System.out.println("Contains 800? " + orderAmounts.contains(800));

        Iterator<Integer> iterator = orderAmounts.iterator();
        System.out.println("Iterating via Iterator:");
        while (iterator.hasNext()) {
            System.out.println("Amount: " + iterator.next());
        }
    }
}
