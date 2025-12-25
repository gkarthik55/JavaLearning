package com.java.ch02oops.core;

/**
 * Demonstrates static nested classes vs. non-static inner classes using Order Management:
 * - Static nested class (TaxCalculator): does NOT need an Order instance; accesses only static members directly.
 * - Non-static inner class (LineItem): tied to an Order instance; accesses both static and instance members.
 */
public class StaticAndInnerClassDemo {

    static class Order {
        private static final String DEFAULT_CURRENCY = "INR";
        private final String orderId;

        Order(String orderId) {
            this.orderId = orderId;
        }

        public static class TaxCalculator {
            public static double calculateGst(double amount, double rate) {
                return amount * rate;
            }

            public void printCurrency() {
                // System.out.println(orderId); // compile error: cannot access instance field directly
                System.out.println("TaxCalculator default currency: " + DEFAULT_CURRENCY);
            }
        }

        public class LineItem {
            private final String productName;
            private final double price;

            LineItem(String productName, double price) {
                this.productName = productName;
                this.price = price;
            }

            public void printSummary() {
                // Inner class can access both static and instance members of enclosing Order.
                System.out.println("Order " + orderId + " -> " + productName
                        + ": " + DEFAULT_CURRENCY + " " + price);
            }
        }
    }

    public static void main(String[] args) {
        // 1. Static nested class: no Order instance required.
        double tax = Order.TaxCalculator.calculateGst(1000.0, 0.18);
        System.out.println("GST calculated via static nested class: " + tax);

        Order.TaxCalculator calculator = new Order.TaxCalculator();
        calculator.printCurrency();

        // 2. Non-static inner class: requires an enclosing Order instance.
        Order order = new Order("ORD-101");
        Order.LineItem item = order.new LineItem("Laptop", 65000.0);
        item.printSummary();
    }
}
