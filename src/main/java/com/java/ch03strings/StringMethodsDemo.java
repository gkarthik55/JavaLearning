package com.java.ch03strings;

/**
 * Demonstrates core java.lang.String methods and immutability
 * using the Customer and Order Management domains.
 *
 * Interview notes:
 * - String is immutable: every transformation returns a new String object.
 * - Use equals() for content comparison; '==' compares object references.
 * - Indices are 0-based; endIndex in substring(start, end) is exclusive.
 */
public class StringMethodsDemo {

    public static void main(String[] args) {
        String customerName = "Arun Kumar";

        // 1. Immutability: calling a method without assigning leaves the original unchanged.
        customerName.toUpperCase();
        System.out.println("Original after ignored toUpperCase(): " + customerName);

        // 2. length() and 0-based charAt().
        System.out.println("Length: " + customerName.length());
        System.out.println("First character (index 0): " + customerName.charAt(0));
        System.out.println("Sixth character (index 5): " + customerName.charAt(5));

        // 3. substring(beginIndex) and substring(beginIndex, endIndex [exclusive]).
        System.out.println("substring(5): " + customerName.substring(5));
        System.out.println("substring(0, 4): " + customerName.substring(0, 4));

        // 4. concat().
        String orderPrefix = "ORD-";
        String orderNumber = "101";
        System.out.println("concat(): " + orderPrefix.concat(orderNumber));

        // 5. indexOf() returns -1 if the substring is not found.
        String orderNote = "Order packed and order shipped";
        System.out.println("indexOf(\"packed\"): " + orderNote.indexOf("packed"));
        System.out.println("indexOf(\"cancelled\"): " + orderNote.indexOf("cancelled"));

        // 6. Content equality: equals() is case-sensitive; equalsIgnoreCase() is not.
        String status = "PAID";
        boolean exactMatch = status.equals("paid");
        boolean ignoreCaseMatch = status.equalsIgnoreCase("paid");
        System.out.println("equals(\"paid\"): " + exactMatch);
        System.out.println("equalsIgnoreCase(\"paid\"): " + ignoreCaseMatch);

        // 7. Case conversion.
        System.out.println("toLowerCase(): " + customerName.toLowerCase());
        System.out.println("toUpperCase(): " + customerName.toUpperCase());

        // 8. trim() removes leading and trailing ASCII whitespace (<= U+0020).
        String rawInput = "  ORD-101  ";
        System.out.println("trim(): \"" + rawInput.trim() + "\"");

        // 9. replace() replaces all matching characters or character sequences.
        String orderCode = "ORD_101_PENDING";
        System.out.println("Original code: " + orderCode);
        System.out.println("replace('_', '-'): " + orderCode.replace('_', '-'));
        System.out.println("replace(\"PENDING\", \"PAID\"): " + orderCode.replace("PENDING", "PAID"));
    }
}
