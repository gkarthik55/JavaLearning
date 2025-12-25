package com.java.ch02oops.polymorphism;

/**
 * Demonstrates Method Hiding vs. Method Overriding using ClassA/ClassB.
 * - Static methods are NOT overridden; redefining them hides the parent method.
 *   Which static method runs depends on the REFERENCE type (compile-time binding).
 * - Instance methods are overridden; which one runs depends on the OBJECT type (runtime binding).
 */
public class MethodHidingDemo {

    static class ClassA {
        static void staticMethod() {
            System.out.println("ClassA staticMethod() [bound to reference type]");
        }

        void instanceMethod() {
            System.out.println("ClassA instanceMethod()");
        }
    }

    static class ClassB extends ClassA {
        // Hides ClassA.staticMethod() (static methods cannot use @Override).
        static void staticMethod() {
            System.out.println("ClassB staticMethod()");
        }

        @Override
        void instanceMethod() {
            System.out.println("ClassB instanceMethod() [bound to runtime object]");
        }
    }

    public static void main(String[] args) {
        ClassA ref = new ClassB();

        // Method hiding: resolved using reference type (ClassA), NOT runtime object (ClassB).
        // Best practice: invoke static methods via class name (ClassA.staticMethod()).
        ref.staticMethod();

        // Method overriding: resolved using runtime object type (ClassB).
        ref.instanceMethod();
    }
}
