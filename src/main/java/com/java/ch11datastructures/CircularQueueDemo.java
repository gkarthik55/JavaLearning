package com.java.ch11datastructures;

import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * Circular array-backed FIFO queue demonstrating modulo wrap-around to reuse freed slots in O(1).
 * Note: For production code, prefer java.util.ArrayDeque.
 */
public class CircularQueueDemo {

    static class CircularQueue {
        private final int[] elements;
        private int front = 0;
        private int rear = 0;
        private int size = 0;

        CircularQueue(int capacity) {
            if (capacity <= 0) {
                throw new IllegalArgumentException("Capacity must be positive");
            }
            this.elements = new int[capacity];
        }

        public boolean enqueue(int value) {
            if (isFull()) {
                System.out.println("Queue is full; rejected " + value);
                return false;
            }
            elements[rear] = value;
            rear = (rear + 1) % elements.length;
            size++;
            return true;
        }

        public int dequeue() {
            if (isEmpty()) {
                throw new NoSuchElementException("Queue is empty");
            }
            int value = elements[front];
            elements[front] = 0; // clear slot for visibility
            front = (front + 1) % elements.length;
            size--;
            return value;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public boolean isFull() {
            return size == elements.length;
        }

        public int size() {
            return size;
        }

        public void printState(String label) {
            StringBuilder logical = new StringBuilder("[");
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    logical.append(", ");
                }
                logical.append(elements[(front + i) % elements.length]);
            }
            logical.append("]");
            System.out.println(label + " -> logical=" + logical + ", backing=" + Arrays.toString(elements));
        }
    }

    public static void main(String[] args) {
        CircularQueue queue = new CircularQueue(5);
        queue.enqueue(5);
        queue.enqueue(2);
        queue.enqueue(7);
        queue.enqueue(3);
        queue.enqueue(9);
        queue.enqueue(1); // rejected (full)
        queue.printState("Initial full");

        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());

        // Wraps around into freed slots 0 and 1.
        queue.enqueue(12);
        queue.enqueue(25);
        queue.printState("After wrap-around");
    }
}
