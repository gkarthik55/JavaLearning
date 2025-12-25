package com.java.ch01basics.enums;

/**
 * An enum defines a fixed set of named constants using the Order Management domain.
 * Internally, each enum implicitly extends java.lang.Enum, has private constructors,
 * and exposes each constant as a public static final instance.
 */
public class OrderStatusEnumDemo {

    // An enum can be declared at top level or inside a class (not inside a method in Java 8).
    enum OrderStatus {
        NEW, PAID, CANCELLED
    }

    /*
     * Conceptual representation of OrderStatus:
     * final class OrderStatus extends Enum<OrderStatus> {
     *     public static final OrderStatus NEW = new OrderStatus("NEW", 0);
     *     public static final OrderStatus PAID = new OrderStatus("PAID", 1);
     *     public static final OrderStatus CANCELLED = new OrderStatus("CANCELLED", 2);
     *     private OrderStatus(String name, int ordinal) { super(name, ordinal); }
     * }
     */

    public static void main(String[] args) {
        OrderStatus status = OrderStatus.NEW;
        System.out.println("Initial status: " + status);

        // '==' is preferred for enum comparison because it is type-safe and null-safe.
        if (status == OrderStatus.NEW) {
            status = OrderStatus.PAID;
        }

        System.out.println("Updated status: " + status);
    }
}
