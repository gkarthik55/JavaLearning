package com.java.ch01basics.enums;

/**
 * Demonstrates predefined enum methods: values(), ordinal(), name(), and valueOf()
 * using the Order Management domain.
 */
public class EnumMethodsDemo {

    enum OrderStatus {
        NEW, PAID, SHIPPED, CANCELLED
    }

    public static void main(String[] args) {
        OrderStatus[] statuses = OrderStatus.values();

        for (OrderStatus status : statuses) {
            // Avoid persisting ordinal() in a database; reordering constants changes ordinals.
            System.out.println(status.name() + " at index " + status.ordinal());
        }

        // valueOf() returns the matching enum constant for the exact name.
        System.out.println("Lookup PAID: " + OrderStatus.valueOf("PAID"));

        try {
            OrderStatus.valueOf("REFUNDED");
        } catch (IllegalArgumentException e) {
            System.out.println("Lookup REFUNDED failed: " + e.getMessage());
        }
    }
}
