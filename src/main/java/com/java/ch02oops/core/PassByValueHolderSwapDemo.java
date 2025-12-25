package com.java.ch02oops.core;

/**
 * Demonstrates why directly swapping two object parameters fails in Java (pass-by-value),
 * and how swapping references inside a mutable holder object succeeds.
 */
public class PassByValueHolderSwapDemo {

    static class ClassA {
        private final int id;
        private final String label;

        ClassA(int id, String label) {
            this.id = id;
            this.label = label;
        }

        void print(String name) {
            System.out.println(name + " -> id=" + id + ", label=" + label);
        }
    }

    static class ReferenceHolder<T> {
        T value;

        ReferenceHolder(T value) {
            this.value = value;
        }
    }

    // Swapping local parameter copies does NOT affect the caller's references.
    public static void swapReferences(ClassA first, ClassA second) {
        ClassA temp = first;
        first = second;
        second = temp;
    }

    // Swapping fields inside holder objects IS visible to the caller.
    public static <T> void swapHolders(ReferenceHolder<T> first, ReferenceHolder<T> second) {
        T temp = first.value;
        first.value = second.value;
        second.value = temp;
    }

    public static void main(String[] args) {
        ClassA first = new ClassA(1, "Primary");
        ClassA second = new ClassA(2, "Secondary");

        swapReferences(first, second);
        System.out.println("After swapReferences(first, second) [unchanged]:");
        first.print("first");
        second.print("second");

        ReferenceHolder<ClassA> holder1 = new ReferenceHolder<>(first);
        ReferenceHolder<ClassA> holder2 = new ReferenceHolder<>(second);

        swapHolders(holder1, holder2);
        System.out.println("\nAfter swapHolders(holder1, holder2) [swapped]:");
        holder1.value.print("holder1.value");
        holder2.value.print("holder2.value");
    }
}
