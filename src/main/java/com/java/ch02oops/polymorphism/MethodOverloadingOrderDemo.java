package com.java.ch02oops.polymorphism;

import java.util.Collections;
import java.util.List;

/**
 * Demonstrates Method Overloading (compile-time polymorphism) using Order Management:
 * same method name with different parameter counts or types.
 * Note: Changing only the return type does NOT create a valid overload.
 */
public class MethodOverloadingOrderDemo {

    static class OrderSearchService {
        public List<String> findOrders(String customerId) {
            return findOrders(customerId, "ALL");
        }

        public List<String> findOrders(String customerId, String status) {
            return findOrders(customerId, status, 50);
        }

        public List<String> findOrders(String customerId, String status, int maxResults) {
            System.out.println("Searching orders -> customer=" + customerId
                    + ", status=" + status
                    + ", maxResults=" + maxResults);
            return Collections.emptyList();
        }
    }

    public static void main(String[] args) {
        OrderSearchService searchService = new OrderSearchService();

        searchService.findOrders("CUST-101");
        searchService.findOrders("CUST-101", "PAID");
        searchService.findOrders("CUST-101", "SHIPPED", 10);
    }
}
