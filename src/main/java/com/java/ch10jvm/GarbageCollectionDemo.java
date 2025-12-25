package com.java.ch10jvm;

/**
 * Demonstrates object reachability patterns that make objects eligible for Garbage Collection
 * (matches Core Java Interview Example Library).
 *
 * Key interview notes:
 * - Objects become eligible for GC when no live reference path reaches them:
 *   1. Nullifying a reference.
 *   2. Reassigning a reference to another object.
 *   3. Local objects created inside a method returning (scope exit).
 *   4. Islands of isolation (objects referencing only each other).
 * - System.gc() / Runtime.getRuntime().gc() is only a HINT to the JVM, never a guarantee.
 * - finalize() was deprecated in Java 9 and marked for removal in Java 18+;
 *   never rely on it for resource cleanup — use try-with-resources (AutoCloseable) instead.
 */
public class GarbageCollectionDemo {

    static class TemporarySession {
        private final String sessionId;

        TemporarySession(String sessionId) {
            this.sessionId = sessionId;
        }

        @Override
        public String toString() {
            return "TemporarySession{id='" + sessionId + "'}";
        }
    }

    private static void createMethodScopedObject() {
        TemporarySession local = new TemporarySession("SES-LOCAL");
        System.out.println("Created inside method: " + local);
        // After this method returns, 'local' is unreachable and eligible for GC.
    }

    public static void main(String[] args) {
        // 1. Nullifying a reference.
        TemporarySession first = new TemporarySession("SES-101");
        System.out.println("Created: " + first);
        first = null; // eligible for GC

        // 2. Reassigning a reference.
        TemporarySession second = new TemporarySession("SES-102");
        TemporarySession third = new TemporarySession("SES-103");
        second = third; // SES-102 is now unreachable and eligible for GC
        System.out.println("Active reference now points to: " + second);

        // 3. Method-local object going out of scope.
        createMethodScopedObject();

        // Requesting GC is advisory only; JVM decides if and when to collect.
        System.gc();
        System.out.println("Requested GC (advisory hint only).");
    }
}
