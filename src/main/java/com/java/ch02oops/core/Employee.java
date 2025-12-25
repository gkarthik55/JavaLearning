package com.java.ch02oops.core;

import java.util.Objects;

/**
 * Reusable Employee model in the same package, used by ObjectCopyAndCloneDemo
 * to demonstrate cross-file class usage, copy constructor, and Cloneable.
 */
public class Employee implements Cloneable {

    private int employeeId;
    private String name;
    private String department;
    private double salary;

    public Employee(int employeeId, String name, String department, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Copy constructor: preferred over clone() in modern Java for copying objects.
    public Employee(Employee other) {
        this.employeeId = other.employeeId;
        this.name = other.name;
        this.department = other.department;
        this.salary = other.salary;
    }

    @Override
    public Employee clone() {
        try {
            // super.clone() performs a shallow field-by-field copy.
            // Safe here because all fields are primitives or immutable (String).
            return (Employee) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Employee implements Cloneable", e);
        }
    }

    public int getEmployeeId() {
        return employeeId;
    }

    // Avoid mutating employeeId while stored in a HashMap/HashSet, as equals()/hashCode() depend on it.
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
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

    @Override
    public String toString() {
        return "Employee{id=" + employeeId
                + ", name='" + name
                + "', department='" + department
                + "', salary=" + salary + "}";
    }
}
