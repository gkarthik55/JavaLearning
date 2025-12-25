package com.java.ch01basics.syntax;

/**
 * Demonstrates widening (implicit) and narrowing (explicit) primitive type conversion.
 */
public class TypeConversion {

    public static void main(String[] args) {
        // 1. Implicit widening: byte -> short -> int -> long -> float -> double
        int intValue = 100;
        long longValue = intValue;
        float floatValue = longValue;
        // Interview note: int/long -> float is implicit widening, yet large values can lose precision.

        System.out.println("Widening -> int: " + intValue + ", long: " + longValue + ", float: " + floatValue);

        // 2. Explicit narrowing: requires a cast and may truncate fractional digits.
        double doubleValue = 100.04;
        long narrowedLong = (long) doubleValue;
        int narrowedInt = (int) narrowedLong;

        System.out.println("Narrowing -> double: " + doubleValue
                + ", long: " + narrowedLong
                + ", int: " + narrowedInt);

        // 3. Narrowing to byte keeps only the low 8 bits (signed two's complement: -128 to 127).
        int largeInt = 257;
        byte fromInt = (byte) largeInt; // 257 -> low 8 bits = 1
        System.out.println("int to byte -> " + largeInt + " becomes " + fromInt);

        double largeDouble = 323.142;
        byte fromDouble = (byte) largeDouble; // truncated to 323 -> low 8 bits = 67
        System.out.println("double to byte -> " + largeDouble + " becomes " + fromDouble);
    }
}
