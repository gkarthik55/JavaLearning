package com.java.ch02oops.objectclass;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Demonstrates overriding equals() and hashCode() together using Employee Management.
 * Interview rule: Equality is based on logical identity (employeeId).
 * If a.equals(b) is true, a.hashCode() == b.hashCode() MUST also be true,
 * otherwise hash-based collections (HashSet, HashMap) fail to recognize equal objects.
 */
public class EqualsAndHashCodeDemo {

    static class Employee {
        private final int employeeId;
        private final String name;
        private final String department;

        Employee(int employeeId, String name, String department) {
            this.employeeId = employeeId;
            this.name = name;
            this.department = department;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Employee)) { // also returns false when obj is null
                return false;
            }
            Employee other = (Employee) obj;
            return this.employeeId == other.employeeId;
        }

        @Override
        public int hashCode() {
            return Objects.hash(employeeId);
        }

        @Override
        public String toString() {
            return "Employee{id=" + employeeId + ", name='" + name + "', dept='" + department + "'}";
        }
    }

    public static void main(String[] args) {
        Employee first = new Employee(101, "Arun", "Engineering");
        Employee duplicate = new Employee(101, "Arun Kumar", "Platform");

        System.out.println("first.equals(duplicate): " + first.equals(duplicate));
        System.out.println("hashCode match: " + (first.hashCode() == duplicate.hashCode()));
        System.out.println("Employee: " + first);

        Set<Employee> uniqueEmployees = new HashSet<>();
        uniqueEmployees.add(first);
        uniqueEmployees.add(duplicate);
        System.out.println("HashSet size (expected 1): " + uniqueEmployees.size());
    }
}
