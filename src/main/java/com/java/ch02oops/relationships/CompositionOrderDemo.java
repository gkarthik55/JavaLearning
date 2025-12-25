package com.java.ch02oops.relationships;

import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates Composition (strong has-a with ownership) using Order Management.
 * Order creates and owns its OrderItem objects (if an Order is discarded, its line items go with it).
 *
 * Design note: Passing an externally created List<Book> into Library is actually Aggregation,
 * not Composition, because those books exist independently outside Library.
 */
public class CompositionOrderDemo {

    static class Product {
        private final String name;

        Product(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    static class Order {
        private final List<OrderItem> items = new ArrayList<>();

        public void addItem(Product product, int quantity) {
            // Order creates and owns the OrderItem lifecycle.
            items.add(new OrderItem(product, quantity));
        }

        public int getItemCount() {
            return items.size();
        }

        public void printItems() {
            for (OrderItem item : items) {
                System.out.println("- " + item.product.getName() + " x " + item.quantity);
            }
        }

        private static class OrderItem {
            private final Product product;
            private final int quantity;

            private OrderItem(Product product, int quantity) {
                this.product = product;
                this.quantity = quantity;
            }
        }
    }

    public static void main(String[] args) {
        Product laptop = new Product("Laptop");
        Product mouse = new Product("Wireless Mouse");

        Order order = new Order();
        order.addItem(laptop, 1);
        order.addItem(mouse, 2);

        System.out.println("Order items (" + order.getItemCount() + "):");
        order.printItems();
    }
}
