package com.java.ch11datastructures;

/**
 * Custom singly linked list implementation demonstrating pointer manipulation
 * (insert at end, insert at head, insert at index, delete at index, traversal).
 *
 * Time complexities:
 * - insertAtStart: O(1)
 * - insert / insertAt / deleteAt: O(n)
 * Note: For production code, use java.util.LinkedList or java.util.ArrayDeque.
 */
public class SinglyLinkedListDemo {

    static class SinglyLinkedList {

        private static class Node {
            int data;
            Node next;

            Node(int data) {
                this.data = data;
            }
        }

        private Node head;
        private int size;

        public void insert(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
            } else {
                Node current = head;
                while (current.next != null) {
                    current = current.next;
                }
                current.next = newNode;
            }
            size++;
        }

        public void insertAtStart(int data) {
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
            size++;
        }

        public void insertAt(int index, int data) {
            if (index < 0 || index > size) {
                throw new IndexOutOfBoundsException("Index " + index + " out of bounds for size " + size);
            }
            if (index == 0) {
                insertAtStart(data);
                return;
            }
            Node current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            Node newNode = new Node(data);
            newNode.next = current.next;
            current.next = newNode;
            size++;
        }

        public int deleteAt(int index) {
            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException("Index " + index + " out of bounds for size " + size);
            }
            int removed;
            if (index == 0) {
                removed = head.data;
                head = head.next;
            } else {
                Node current = head;
                for (int i = 0; i < index - 1; i++) {
                    current = current.next;
                }
                Node target = current.next;
                removed = target.data;
                current.next = target.next;
            }
            size--;
            return removed;
        }

        public void print() {
            if (head == null) {
                System.out.println("[]");
                return;
            }
            StringBuilder sb = new StringBuilder("[");
            Node current = head;
            while (current != null) {
                sb.append(current.data);
                if (current.next != null) {
                    sb.append(" -> ");
                }
                current = current.next;
            }
            sb.append("]");
            System.out.println(sb);
        }
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.insert(5);
        list.insert(12);
        list.insert(3);
        list.insertAtStart(25);
        list.insertAt(0, 18);

        System.out.print("After inserts: ");
        list.print();

        int deleted = list.deleteAt(2);
        System.out.println("Deleted at index 2: " + deleted);
        System.out.print("After delete:  ");
        list.print();
    }
}
