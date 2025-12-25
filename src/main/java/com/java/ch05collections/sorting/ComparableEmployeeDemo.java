package com.java.ch05collections.sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Demonstrates natural ordering with Comparable using the Employee Management domain
 * (matches Core Java Interview Example Library).
 *
 * Interview rules:
 * - Comparable defines a class's single NATURAL ordering inside the class itself (compareTo).
 * - Always return negative, 0, or positive; use Integer.compare() to avoid overflow and
 *   preserve reflexivity/antisymmetry (never return only 1 or -1 without a 0 case).
 */
public class ComparableEmployeeDemo {

    static class Employee implements Comparable<Employee> {
        private final int employeeId;
        private final String name;
        private final double salary;

        Employee(int employeeId, String name, double salary) {
            this.employeeId = employeeId;
            this.name = name;
            this.salary = salary;
        }

        public int getEmployeeId() {
            return employeeId;
        }

        public String getName() {
            return name;
        }

        public double getSalary() {
            return salary;
        }

        @Override
        public int compareTo(Employee other) {
            // Natural order: ascending employeeId (overflow-safe, returns 0 when equal).
            return Integer.compare(this.employeeId, other.employeeId);
        }

        @Override
        public String toString() {
            return "Employee{id=" + employeeId + ", name='" + name + "', salary=" + salary + "}";
        }
    }

    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(103, "Ravi", 72000.0));
        employees.add(new Employee(101, "Arun", 85000.0));
        employees.add(new Employee(102, "Priya", 90000.0));

        System.out.println("Before sorting: " + employees);
        Collections.sort(employees);
        System.out.println("After Comparable sort (by ID): " + employees);
    }
}
