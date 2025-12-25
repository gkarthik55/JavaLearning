package com.java.ch09java8features;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Demonstrates filter(), map(), sorted(), reduce() and Collectors using an Order Management report.
 *
 * Interview takeaway:
 * A stream does not store or modify its source. Build the pipeline (filter -> map -> collect)
 * and finish with one terminal operation.
 *
 * Note: double keeps the example simple; production money handling needs a stronger representation.
 */
public class StreamOrderReportDemo {

    enum OrderStatus {
        NEW, PAID, CANCELLED
    }

    static class Order {
        private final String id;
        private final OrderStatus status;
        private final double total;

        Order(String id, OrderStatus status, double total) {
            this.id = id;
            this.status = status;
            this.total = total;
        }

        String getId() {
            return id;
        }

        OrderStatus getStatus() {
            return status;
        }

        double getTotal() {
            return total;
        }

        @Override
        public String toString() {
            return id + " (" + status + ", " + total + ")";
        }
    }

    public static void main(String[] args) {
        List<Order> orders = Arrays.asList(
                new Order("ORD-101", OrderStatus.PAID, 25000.0),
                new Order("ORD-102", OrderStatus.NEW, 30000.0),
                new Order("ORD-103", OrderStatus.PAID, 28000.0),
                new Order("ORD-104", OrderStatus.CANCELLED, 28000.0),
                new Order("ORD-105", OrderStatus.PAID, 90000.0));

        // filter + map + collect: IDs of paid orders.
        List<String> paidOrderIds = orders.stream()
                .filter(order -> order.getStatus() == OrderStatus.PAID)
                .map(Order::getId)
                .collect(Collectors.toList());
        System.out.println("Paid order IDs: " + paidOrderIds);

        // filter + collect: whole objects, highest total first.
        List<Order> highValueOrders = orders.stream()
                .filter(order -> order.getTotal() > 50000.0)
                .sorted(Comparator.comparingDouble(Order::getTotal).reversed())
                .collect(Collectors.toList());
        System.out.println("High value orders: " + highValueOrders);

        // map + reduce: total of all orders.
        double grandTotal = orders.stream()
                .map(Order::getTotal)
                .reduce(0.0, Double::sum);
        System.out.println("Grand total (reduce): " + grandTotal);

        // Primitive stream: avoids boxing for numeric sums.
        double paidTotal = orders.stream()
                .filter(order -> order.getStatus() == OrderStatus.PAID)
                .mapToDouble(Order::getTotal)
                .sum();
        System.out.println("Paid total (mapToDouble): " + paidTotal);

        // groupingBy: order count per status.
        Map<OrderStatus, Long> countByStatus = orders.stream()
                .collect(Collectors.groupingBy(Order::getStatus, Collectors.counting()));
        System.out.println("Orders per status: " + countByStatus);
    }
}
