package com.java.ch09java8features;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Demonstrates the four kinds of Java 8 method references (::) using Order Management:
 * 1. Static method reference (ClassName::staticMethod)
 * 2. Instance method reference on a particular object (System.out::println)
 * 3. Instance method reference on an arbitrary object of a type (String::toUpperCase)
 * 4. Constructor reference (ClassName::new)
 */
public class MethodReferenceDemo {

    static class Order {
        private final String orderCode;

        Order(String orderCode) {
            this.orderCode = orderCode;
        }

        @Override
        public String toString() {
            return "Order[" + orderCode + "]";
        }
    }

    public static void printDoubleAmount(int amount) {
        System.out.println("Doubled amount: " + (amount * 2));
    }

    public static void main(String[] args) {
        List<Integer> orderAmounts = Arrays.asList(100, 200, 300, 400);

        System.out.println("Instance method on object (System.out::println):");
        orderAmounts.forEach(System.out::println);

        System.out.println("\nStatic method reference (MethodReferenceDemo::printDoubleAmount):");
        orderAmounts.forEach(MethodReferenceDemo::printDoubleAmount);

        List<String> orderCodes = Arrays.asList("ord-101", "ord-102", "ord-103");
        System.out.println("\nInstance method on arbitrary object (String::toUpperCase):");
        orderCodes.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);

        System.out.println("\nConstructor reference (Order::new):");
        Function<String, Order> orderCreator = Order::new;
        List<Order> orders = orderCodes.stream()
                .map(orderCreator)
                .collect(Collectors.toList());
        System.out.println(orders);
    }
}
