package com.java.ch02oops.pillars;

/**
 * Demonstrates single, hierarchical, and multilevel inheritance with constructor chaining (super)
 * using the Employee Management domain (genuine is-a relationships).
 */
public class InheritanceEmployeeDemo {

    static class Employee {
        private final int id;
        private final String name;
        private double baseSalary;

        Employee(int id, String name, double baseSalary) {
            this.id = id;
            this.name = name;
            this.baseSalary = baseSalary;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public double getBaseSalary() {
            return baseSalary;
        }

        public void applyRaise(double amount) {
            this.baseSalary += amount;
        }

        public double calculateTotalCompensation() {
            return baseSalary;
        }

        @Override
        public String toString() {
            return "Employee{id=" + id + ", name='" + name + "', totalComp=" + calculateTotalCompensation() + "}";
        }
    }

    // Single / hierarchical inheritance: Manager extends Employee.
    static class Manager extends Employee {
        private final double bonus;

        Manager(int id, String name, double baseSalary, double bonus) {
            super(id, name, baseSalary);
            this.bonus = bonus;
        }

        @Override
        public double calculateTotalCompensation() {
            return getBaseSalary() + bonus;
        }

        @Override
        public String toString() {
            return "Manager{id=" + getId() + ", name='" + getName()
                    + "', totalComp=" + calculateTotalCompensation() + "}";
        }
    }

    // Multilevel inheritance: Director -> Manager -> Employee.
    static class Director extends Manager {
        private final double equityGrant;

        Director(int id, String name, double baseSalary, double bonus, double equityGrant) {
            super(id, name, baseSalary, bonus);
            this.equityGrant = equityGrant;
        }

        @Override
        public double calculateTotalCompensation() {
            return super.calculateTotalCompensation() + equityGrant;
        }

        @Override
        public String toString() {
            return "Director{id=" + getId() + ", name='" + getName()
                    + "', totalComp=" + calculateTotalCompensation() + "}";
        }
    }

    // Hierarchical sibling: Developer extends Employee.
    static class Developer extends Employee {
        private final String primarySkill;

        Developer(int id, String name, double baseSalary, String primarySkill) {
            super(id, name, baseSalary);
            this.primarySkill = primarySkill;
        }

        @Override
        public String toString() {
            return "Developer{id=" + getId() + ", name='" + getName()
                    + "', skill='" + primarySkill
                    + "', totalComp=" + calculateTotalCompensation() + "}";
        }
    }

    public static void main(String[] args) {
        Employee developer = new Developer(101, "Arun", 80000.0, "Java");
        developer.applyRaise(5000.0);
        System.out.println(developer);

        Employee director = new Director(
                201, "Priya", 150000.0, 30000.0, 25000.0);
        System.out.println(director);
    }
}
