package com.java.ch05collections.sorting;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Demonstrates custom/alternate sorting with Comparator using the Employee Management domain
 * (matches Core Java Interview Example Library).
 *
 * Interview comparison (Comparable vs. Comparator):
 * - Comparable (java.lang): natural ordering defined inside the class; one ordering per class.
 * - Comparator (java.util): external, flexible ordering; define as many strategies as needed.
 */
public class ComparatorEmployeeDemo {

    static class Employee {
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
        public String toString() {
            return "Employee{id=" + employeeId + ", name='" + name + "', salary=" + salary + "}";
        }
    }

    // Classic named Comparator class (overflow-safe comparison).
    static class SortByEmployeeId implements Comparator<Employee> {
        @Override
        public int compare(Employee first, Employee second) {
            return Integer.compare(first.getEmployeeId(), second.getEmployeeId());
        }
    }

    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(103, "Ravi", 72000.0));
        employees.add(new Employee(101, "Arun", 85000.0));
        employees.add(new Employee(102, "Priya", 90000.0));

        System.out.println("Unsorted: " + employees);

        // 1. Named Comparator class.
        employees.sort(new SortByEmployeeId());
        System.out.println("By ID (named Comparator): " + employees);

        // 2. Java 8 method reference Comparator.
        employees.sort(Comparator.comparing(Employee::getName));
        System.out.println("By name (Comparator.comparing): " + employees);

        // 3. Reversed primitive Comparator with tie-breaker.
        employees.sort(Comparator.comparingDouble(Employee::getSalary).reversed()
                .thenComparing(Employee::getName));
        System.out.println("By salary desc, then name: " + employees);
    }
}
