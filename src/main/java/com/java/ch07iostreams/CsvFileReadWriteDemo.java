package com.java.ch07iostreams;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates reading and writing simple CSV files using UTF-8 BufferedReader and BufferedWriter
 * with the Employee Management domain.
 *
 * Production note: Simple line.split(",") works only for unquoted CSV values.
 * For production CSV files containing quoted commas, escaped quotes, or embedded newlines,
 * use a dedicated CSV parser library (such as OpenCSV or Apache Commons CSV).
 */
public class CsvFileReadWriteDemo {

    static class Employee {
        private final int employeeId;
        private final String name;
        private final String department;
        private final int salary;

        Employee(int employeeId, String name, String department, int salary) {
            this.employeeId = employeeId;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        public int getEmployeeId() {
            return employeeId;
        }

        public String getName() {
            return name;
        }

        public String getDepartment() {
            return department;
        }

        public int getSalary() {
            return salary;
        }

        @Override
        public String toString() {
            return "Employee{id=" + employeeId
                    + ", name='" + name
                    + "', department='" + department
                    + "', salary=" + salary + "}";
        }
    }

    public static void main(String[] args) throws IOException {
        Path inputCsv = Files.createTempFile("employees-input-", ".csv");
        Path outputCsv = Files.createTempFile("employees-engineering-", ".csv");

        try {
            // 1. Create a sample UTF-8 CSV file.
            try (BufferedWriter writer = Files.newBufferedWriter(inputCsv, StandardCharsets.UTF_8)) {
                writer.write("employeeId,name,department,salary");
                writer.newLine();
                writer.write("101,Arun,Engineering,85000");
                writer.newLine();
                writer.write("102,Priya,Payments,92000");
                writer.newLine();
                writer.write("103,Ravi,Engineering,78000");
                writer.newLine();
            }

            // 2. Read CSV rows into Employee objects, skipping header and blank lines.
            List<Employee> employees = new ArrayList<>();
            try (BufferedReader reader = Files.newBufferedReader(inputCsv, StandardCharsets.UTF_8)) {
                String line = reader.readLine(); // skip header row
                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty()) {
                        continue;
                    }
                    String[] fields = line.split(",");
                    if (fields.length != 4) {
                        continue;
                    }
                    employees.add(new Employee(
                            Integer.parseInt(fields[0].trim()),
                            fields[1].trim(),
                            fields[2].trim(),
                            Integer.parseInt(fields[3].trim())
                    ));
                }
            }

            System.out.println("Loaded employees (" + employees.size() + "):");
            for (Employee employee : employees) {
                System.out.println(employee);
            }

            // 3. Write filtered Engineering employees to a new CSV file.
            try (BufferedWriter writer = Files.newBufferedWriter(outputCsv, StandardCharsets.UTF_8)) {
                writer.write("employeeId,name,department,salary");
                writer.newLine();
                for (Employee employee : employees) {
                    if ("Engineering".equals(employee.getDepartment())) {
                        writer.write(employee.getEmployeeId() + ","
                                + employee.getName() + ","
                                + employee.getDepartment() + ","
                                + employee.getSalary());
                        writer.newLine();
                    }
                }
            }

            System.out.println("\nFiltered Engineering CSV:");
            for (String line : Files.readAllLines(outputCsv, StandardCharsets.UTF_8)) {
                System.out.println(line);
            }
        } finally {
            Files.deleteIfExists(inputCsv);
            Files.deleteIfExists(outputCsv);
        }
    }
}
