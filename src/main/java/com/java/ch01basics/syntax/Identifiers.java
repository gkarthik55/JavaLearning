package com.java.ch01basics.syntax;

/**
 * Valid Java identifier rules:
 * - Must start with a letter (a-z, A-Z), underscore (_), or dollar sign ($).
 * - Subsequent characters may also include digits (0-9).
 * - Cannot be a Java keyword (e.g., class, int, public) or contain spaces/hyphens.
 * - Identifiers are case-sensitive.
 */
public class Identifiers {

    public static void main(String[] args) {
        // Case sensitivity: these three are distinct identifiers.
        int orderCount = 5;
        int OrderCount = 10;
        int ORDER_COUNT = 15;

        // Valid prefixes and characters (prefer camelCase for variables in real code).
        int _internalId = 101;
        int $currencyCode = 840;
        int total_items = 3;
        int order123 = 42;

        // Invalid examples (do not compile):
        // int 123order = 1;    // cannot start with a digit
        // int order-id = 1;    // hyphen is not allowed
        // int class = 1;       // reserved keyword

        System.out.println("orderCount: " + orderCount);
        System.out.println("OrderCount: " + OrderCount);
        System.out.println("ORDER_COUNT: " + ORDER_COUNT);
        System.out.println("_internalId: " + _internalId);
        System.out.println("$currencyCode: " + $currencyCode);
        System.out.println("total_items: " + total_items);
        System.out.println("order123: " + order123);
    }
}
