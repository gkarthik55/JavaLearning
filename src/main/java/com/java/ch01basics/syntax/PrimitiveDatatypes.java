package com.java.ch01basics.syntax;

/**
 * Demonstrates Java's 8 primitive data types, sizes, and byte overflow.
 * Note: Default values apply only to instance/static fields; local variables must be initialized before use.
 */
public class PrimitiveDatatypes {

    public static void main(String[] args) {
        // 1. Boolean (true or false)
        boolean isActive = true;
        if (isActive) { // prefer if (isActive) over if (isActive == true)
            System.out.println("Boolean value is true");
        }

        // 2. Integer types: byte (1B), short (2B), int (4B), long (8B)
        byte byteValue = 4; // range: -128 to 127
        // byte invalidByte = 128; // compile error: exceeds byte max (127)

        short shortValue = 56; // range: -32,768 (-2^15) to 32,767 (2^15 - 1)
        // short invalidShort = 32768; // compile error: exceeds short max (32,767)

        int intValue = 89;
        long longValue = 9876543210L; // 'L' suffix required for literals outside int range

        // 3. Floating-point types: float (4B), double (8B)
        // Decimal literals default to double; use 'f' suffix for float.
        // Binary floating-point values can round (e.g., 4.7333434f prints as 4.7333436); money needs an exact representation in production code.
        float floatValue = 4.7333434f;
        double doubleValue = 4.355453532;

        // 4. Character type: char (2B, unsigned UTF-16 code unit: 0 to 65,535)
        char charValue = 'A';

        // Byte overflow demonstration: wraps around in two's complement (-128 to 127)
        byte counter = 126;
        System.out.println("Start: " + counter);
        counter++;
        System.out.println("After +1: " + counter); // 127 (max)
        counter++;
        System.out.println("After +1 (overflow): " + counter); // -128 (min)
        counter--;
        System.out.println("After -1 (underflow back): " + counter); // 127

        System.out.println("Sizes (bytes) -> byte: " + Byte.BYTES
                + ", short: " + Short.BYTES
                + ", int: " + Integer.BYTES
                + ", long: " + Long.BYTES
                + ", float: " + Float.BYTES
                + ", double: " + Double.BYTES
                + ", char: " + Character.BYTES);

        System.out.println("char: " + charValue);
        System.out.println("int: " + intValue);
        System.out.println("long: " + longValue);
        System.out.println("byte: " + byteValue);
        System.out.println("short: " + shortValue);
        System.out.println("float: " + floatValue);
        System.out.println("double: " + doubleValue);
    }
}
