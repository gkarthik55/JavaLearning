package com.java.ch02oops.objectclass;

/**
 * Demonstrates that java.lang.Object is the root of the Java class hierarchy,
 * so an Object reference can hold any reference type (and primitives via autoboxing).
 */
public class ObjectReferenceFlexibilityDemo {

    public static void main(String[] args) {
        Object value;

        value = 'A';    // autoboxed to Character
        System.out.println(value.getClass().getName());

        value = 1;      // autoboxed to Integer
        System.out.println(value.getClass().getName());

        value = "Hi";   // String (already a reference type)
        System.out.println(value.getClass().getName());

        value = 1.222;  // autoboxed to Double
        System.out.println(value.getClass().getName());

        value = false;  // autoboxed to Boolean
        System.out.println(value.getClass().getName());
    }
}
