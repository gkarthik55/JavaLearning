package com.java.ch11datastructures;

import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * Resizable array-backed LIFO stack demonstrating dynamic expansion (2x when full)
 * and shrinking (halved when <= 25% full to avoid resize thrashing).
 */
public class DynamicStackDemo {

    static class DynamicStack {
        private static final int MIN_CAPACITY = 2;
        private int[] elements = new int[MIN_CAPACITY];
        private int top = 0;

        public void push(int value) {
            if (top == elements.length) {
                resize(elements.length * 2);
            }
            elements[top++] = value;
        }

        public int pop() {
            if (isEmpty()) {
                throw new NoSuchElementException("Stack underflow");
            }
            int value = elements[--top];
            elements[top] = 0;

            // Shrink at 25% utilization (not 50%) to prevent repeated grow/shrink thrashing.
            if (elements.length > MIN_CAPACITY && top <= elements.length / 4) {
                resize(Math.max(MIN_CAPACITY, elements.length / 2));
            }
            return value;
        }

        public int peek() {
            if (isEmpty()) {
                throw new NoSuchElementException("Stack is empty");
            }
            return elements[top - 1];
        }

        private void resize(int newCapacity) {
            elements = Arrays.copyOf(elements, newCapacity);
        }

        public boolean isEmpty() {
            return top == 0;
        }

        public int size() {
            return top;
        }

        public int capacity() {
            return elements.length;
        }

        public void printState(String label) {
            System.out.println(label + " -> size=" + top
                    + ", capacity=" + elements.length
                    + ", backing=" + Arrays.toString(elements));
        }
    }

    public static void main(String[] args) {
        DynamicStack stack = new DynamicStack();
        stack.push(5);
        stack.push(12);
        stack.push(3);
        stack.push(10);
        stack.push(7);
        stack.push(25);
        stack.printState("After 6 pushes");

        for (int i = 0; i < 4; i++) {
            System.out.println("Popped: " + stack.pop());
        }
        stack.printState("After 4 pops");
    }
}
