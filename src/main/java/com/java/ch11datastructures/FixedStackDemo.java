package com.java.ch11datastructures;

import java.util.NoSuchElementException;

/**
 * Array-backed fixed-capacity LIFO stack demonstrating push, pop, peek, overflow, and underflow.
 * Note: For production code, prefer Deque<T> implemented by ArrayDeque.
 */
public class FixedStackDemo {

    static class FixedStack {
        private final int[] elements;
        private int top = 0;

        FixedStack(int capacity) {
            if (capacity <= 0) {
                throw new IllegalArgumentException("Capacity must be positive");
            }
            this.elements = new int[capacity];
        }

        public void push(int value) {
            if (top == elements.length) {
                throw new IllegalStateException("Stack overflow (capacity=" + elements.length + ")");
            }
            elements[top++] = value;
        }

        public int pop() {
            if (isEmpty()) {
                throw new NoSuchElementException("Stack underflow");
            }
            int value = elements[--top];
            elements[top] = 0;
            return value;
        }

        public int peek() {
            if (isEmpty()) {
                throw new NoSuchElementException("Stack is empty");
            }
            return elements[top - 1];
        }

        public boolean isEmpty() {
            return top == 0;
        }

        public int size() {
            return top;
        }
    }

    public static void main(String[] args) {
        FixedStack stack = new FixedStack(3);
        stack.push(10);
        stack.push(20);
        System.out.println("Peek: " + stack.peek());
        System.out.println("Pop:  " + stack.pop());
        System.out.println("Pop:  " + stack.pop());

        try {
            stack.pop();
        } catch (NoSuchElementException e) {
            System.out.println("Caught underflow: " + e.getMessage());
        }
    }
}
