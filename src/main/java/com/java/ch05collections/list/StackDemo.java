package com.java.ch05collections.list;

import java.util.Stack;

/**
 * Demonstrates LIFO (Last-In, First-Out) behavior using Stack with Order processing history.
 *
 * Interview note:
 * java.util.Stack is a legacy synchronized class extending Vector.
 * In modern Java, prefer Deque<T> implemented by ArrayDeque for single-threaded stacks
 * because it avoids unnecessary synchronization overhead and enforces a clean stack contract.
 */
public class StackDemo {

    public static void main(String[] args) {
        Stack<String> orderActions = new Stack<>();
        orderActions.push("CREATED");
        orderActions.push("PAYMENT_AUTHORIZED");
        orderActions.push("PACKED");
        orderActions.push("SHIPPED");
        orderActions.push("DISPATCHED");

        System.out.println("Top action (peek): " + orderActions.peek());
        String undone = orderActions.pop();
        System.out.println("Undone action (pop): " + undone);
        System.out.println("Remaining history: " + orderActions);
    }
}
