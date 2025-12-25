package com.java.ch02oops.core;

/**
 * Demonstrates using a class from another file in the same package (Employee),
 * and compares reference aliasing, copy constructor, and Object.clone().
 */
public class ObjectCopyAndCloneDemo {

    public static void main(String[] args) {
        Employee original = new Employee(101, "Arun", "Engineering", 75000.0);
        System.out.println("Original: " + original);

        // 1. Reference copy (aliasing): NOT a new object.
        //    Both variables point to the same heap instance, so mutating one mutates the other.
        Employee alias = original;
        alias.setDepartment("Platform");
        System.out.println("\nAfter alias.setDepartment(\"Platform\"):");
        System.out.println("alias:    " + alias + " (same object: " + (alias == original) + ")");
        System.out.println("original: " + original);

        // 2. Copy constructor: creates a separate independent object.
        //    (If an object held mutable nested objects, a deep copy would copy those too.)
        Employee copyFromConstructor = new Employee(original);
        copyFromConstructor.setDepartment("Payments");
        System.out.println("\nAfter copyFromConstructor.setDepartment(\"Payments\"):");
        System.out.println("copy:     " + copyFromConstructor + " (same object: " + (copyFromConstructor == original) + ")");
        System.out.println("original: " + original);

        // 3. clone(): creates a new object via Object.clone() (requires Cloneable).
        Employee cloned = original.clone();
        cloned.setDepartment("Architecture");
        System.out.println("\nAfter cloned.setDepartment(\"Architecture\"):");
        System.out.println("cloned:   " + cloned + " (same object: " + (cloned == original) + ")");
        System.out.println("original: " + original);
    }
}
