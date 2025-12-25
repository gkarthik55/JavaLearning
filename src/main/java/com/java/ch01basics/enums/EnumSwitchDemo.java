package com.java.ch01basics.enums;

/**
 * Demonstrates using an enum inside a switch statement and parsing with valueOf()
 * using the Order Management domain.
 */
public class EnumSwitchDemo {

    enum OrderStatus {
        NEW, PROCESSING, SHIPPED, DELIVERED, CANCELLED
    }

    static class OrderTracker {
        private final OrderStatus status;

        OrderTracker(OrderStatus status) {
            this.status = status;
        }

        public void printStatusMessage() {
            switch (status) {
                case NEW:
                    System.out.println(status + ": Order received and awaiting payment.");
                    break;
                case PROCESSING:
                    System.out.println(status + ": Order is being packed.");
                    break;
                case SHIPPED:
                case DELIVERED:
                    System.out.println(status + ": Order has left the warehouse.");
                    break;
                default:
                    System.out.println(status + ": Order will not be fulfilled.");
                    break;
            }
        }
    }

    public static void main(String[] args) {
        describeOrderStatus("NEW");
        describeOrderStatus("SHIPPED");
        describeOrderStatus("CANCELLED");
        describeOrderStatus("shipped"); // valueOf() is case-sensitive -> IllegalArgumentException
    }

    private static void describeOrderStatus(String input) {
        try {
            OrderStatus status = OrderStatus.valueOf(input);
            new OrderTracker(status).printStatusMessage();
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid order status: \"" + input + "\" (valueOf is case-sensitive).");
        }
    }
}
