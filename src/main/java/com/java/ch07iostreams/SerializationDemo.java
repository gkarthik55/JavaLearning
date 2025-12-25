package com.java.ch07iostreams;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Demonstrates Java Serialization and Deserialization using the Employee Management domain.
 *
 * Key interview rules:
 * - Always declare serialVersionUID to control version compatibility across class changes.
 * - Normal instance fields are serialized and restored.
 * - transient fields are skipped during serialization and restored as default values (null / 0 / false).
 * - static fields belong to the class, not the object, so they are NOT serialized
 *   (reading them in the same JVM still shows the current in-memory static value).
 * - A transient final compile-time constant is inlined by javac and still reads its constant value;
 *   a transient blank final initialized in a constructor deserializes to its default value.
 */
public class SerializationDemo {

    static class EmployeeSession implements Serializable {
        private static final long serialVersionUID = 1L;

        private final int employeeId;
        private final String name;
        private final transient String authToken; // skipped; deserializes to null
        private final transient String role = "ENGINEER"; // compile-time constant, inlined by javac
        private static String companyName = "HealthTech Systems"; // class-level, not serialized

        EmployeeSession(int employeeId, String name, String authToken) {
            this.employeeId = employeeId;
            this.name = name;
            this.authToken = authToken;
        }

        @Override
        public String toString() {
            return "EmployeeSession{id=" + employeeId
                    + ", name='" + name
                    + "', authToken=" + authToken
                    + ", role='" + role
                    + "', company='" + companyName + "'}";
        }
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Path tempFile = Files.createTempFile("employee-session-", ".ser");
        EmployeeSession original = new EmployeeSession(101, "Arun", "secret-token-xyz");

        try {
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(tempFile.toFile()))) {
                out.writeObject(original);
            }

            // Changing the static field proves deserialization does NOT restore old static state.
            EmployeeSession.companyName = "Updated HealthTech";

            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(tempFile.toFile()))) {
                EmployeeSession restored = (EmployeeSession) in.readObject();
                System.out.println("Original: " + original);
                System.out.println("Restored: " + restored);
            }
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }
}
