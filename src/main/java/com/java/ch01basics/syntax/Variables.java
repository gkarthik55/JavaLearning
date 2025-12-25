package com.java.ch01basics.syntax;

/**
 * Demonstrates local, instance, static (class), and final variables using Employee Management.
 */
public class Variables {

    static class Employee {
        // Static (class) variable: shared across all instances of Employee.
        static int employeeCount = 0;

        // Final constant: cannot be reassigned after initialization.
        static final String DEFAULT_DEPARTMENT = "Engineering";

        // Instance variables: separate copy per object; get default values (0, null).
        int id;
        String name;

        // Blank final instance variable: must be initialized in every constructor.
        final String employeeCode;

        Employee(String employeeCode) {
            this.employeeCode = employeeCode;
            employeeCount++;
        }
    }

    public static void main(String[] args) {
        // Local variable: declared inside a method; must be initialized before use.
        int age = 28;
        age = age + 1;
        System.out.println("Local variable age: " + age);

        // Local final variable: can be assigned only once.
        final int maxRetries = 3;
        // maxRetries = 5; // compile error: cannot reassign a final variable
        System.out.println("Local final maxRetries: " + maxRetries);

        Employee employee = new Employee("EMP-101");
        System.out.println("Default instance values -> id: " + employee.id + ", name: " + employee.name);

        employee.id = 101;
        employee.name = "Arun";
        System.out.println("Assigned -> code: " + employee.employeeCode
                + ", id: " + employee.id
                + ", name: " + employee.name
                + ", dept: " + Employee.DEFAULT_DEPARTMENT);

        // Accessing static variable via class name (preferred over instance reference).
        new Employee("EMP-102");
        System.out.println("Static employeeCount: " + Employee.employeeCount);
    }
}
