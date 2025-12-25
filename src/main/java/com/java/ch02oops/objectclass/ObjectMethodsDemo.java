package com.java.ch02oops.objectclass;

import java.util.Objects;

/**
 * Demonstrates core java.lang.Object methods inherited by every Java class using Employee Management:
 * toString(), equals(), hashCode(), and getClass().
 *
 * Contract rule: Whenever you override equals(), always override hashCode() consistently
 * so hash-based collections like HashMap and HashSet behave correctly.
 */
public class ObjectMethodsDemo {

    static class Employee {
        private final int employeeId;
        private final String name;

        Employee(int employeeId, String name) {
            this.employeeId = employeeId;
            this.name = name;
        }

        @Override
        public String toString() {
            return "Employee{id=" + employeeId + ", name='" + name + "'}";
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Employee)) {
                return false;
            }
            Employee other = (Employee) obj;
            return employeeId == other.employeeId;
        }

        @Override
        public int hashCode() {
            return Objects.hash(employeeId);
        }
    }

    public static void main(String[] args) {
        Employee first = new Employee(101, "Arun");
        Employee second = new Employee(101, "Arun");

        System.out.println("toString(): " + first);
        System.out.println("getClass(): " + first.getClass().getName());
        System.out.println("equals():   " + first.equals(second));
        System.out.println("hashCodes:  " + first.hashCode() + " vs " + second.hashCode());
    }
}
