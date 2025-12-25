package com.java.ch02oops.relationships;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Demonstrates Aggregation (weak has-a without lifecycle ownership) using Employee Management.
 * Employees exist independently of Departments, and Departments are referenced by Company.
 */
public class AggregationEmployeeDemo {

    static class Employee {
        private final int employeeId;
        private final String name;

        Employee(int employeeId, String name) {
            this.employeeId = employeeId;
            this.name = name;
        }

        public int getEmployeeId() {
            return employeeId;
        }

        public String getName() {
            return name;
        }
    }

    static class Department {
        private final String name;
        private final List<Employee> employees;

        Department(String name, List<Employee> employees) {
            this.name = name;
            this.employees = Collections.unmodifiableList(new ArrayList<>(employees));
        }

        public String getName() {
            return name;
        }

        public List<Employee> getEmployees() {
            return employees;
        }
    }

    static class Company {
        private final String name;
        private final List<Department> departments;

        Company(String name, List<Department> departments) {
            this.name = name;
            this.departments = Collections.unmodifiableList(new ArrayList<>(departments));
        }

        public String getName() {
            return name;
        }

        public int getTotalEmployeeCount() {
            int total = 0;
            for (Department department : departments) {
                total += department.getEmployees().size();
            }
            return total;
        }
    }

    public static void main(String[] args) {
        List<Employee> engineeringEmployees = Arrays.asList(
                new Employee(101, "Arun"),
                new Employee(102, "Priya")
        );
        List<Employee> paymentsEmployees = Arrays.asList(
                new Employee(201, "Ravi"),
                new Employee(202, "Neha")
        );

        Department engineering = new Department("Engineering", engineeringEmployees);
        Department payments = new Department("Payments", paymentsEmployees);

        Company company = new Company("HealthTech Systems", Arrays.asList(engineering, payments));

        System.out.println("Total employees in " + company.getName() + ": "
                + company.getTotalEmployeeCount());
    }
}
