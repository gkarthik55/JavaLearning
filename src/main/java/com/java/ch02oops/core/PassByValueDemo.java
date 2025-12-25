package com.java.ch02oops.core;

/**
 * Demonstrates that Java is strictly pass-by-value using ClassA/ClassB.
 * For object parameters, the copied value is the reference:
 * - Mutating fields on the referenced object IS visible to the caller.
 * - Reassigning the parameter reference is NOT visible to the caller.
 */
public class PassByValueDemo {

    static class ClassA {
        int value;

        ClassA(int value) {
            this.value = value;
        }
    }

    static class ClassB {
        void modify(ClassA object) {
            // Mutates the caller's object through the copied reference.
            object.value = 20;

            // Reassigns only the local copy of the reference; caller is unaffected.
            object = new ClassA(30);
            System.out.println("Inside modify() after reassignment: " + object.value);
        }
    }

    public static void main(String[] args) {
        ClassA object = new ClassA(10);
        System.out.println("Before modify(): " + object.value);

        new ClassB().modify(object);

        System.out.println("After modify():  " + object.value); // 20, not 30
    }
}
