package com.java.ch04arrays;

/**
 * Demonstrates an array of object references using the Employee Management domain.
 *
 * Interview note: Creating Employee[] allocates slots for references (defaulting to null),
 * NOT Employee objects. Each element must be initialized before invoking methods on it,
 * otherwise a NullPointerException is thrown.
 */
public class ObjectArrayDemo {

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
        public String toString() {
            return "Employee{id=" + employeeId + ", name='" + name + "', department='" + department + "'}";
        }
    }

    public static void main(String[] args) {
        Employee[] employees = new Employee[] {
                new Employee(101, "Arun", "Engineering"),
                new Employee(102, "Priya", "Payments"),
                new Employee(103, "Ravi", "Platform")
        };

        System.out.println("Employee directory (" + employees.length + "):");
        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }
}
