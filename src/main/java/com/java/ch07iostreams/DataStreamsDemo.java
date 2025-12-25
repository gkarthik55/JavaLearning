package com.java.ch07iostreams;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Demonstrates writing and reading typed primitive values and UTF strings with
 * DataOutputStream and DataInputStream using the Order Management domain.
 *
 * Interview notes:
 * - Data streams preserve Java binary types (int, double, boolean, UTF string).
 * - Values MUST be read back in the exact same order and types in which they were written.
 * - Always use try-with-resources to guarantee streams close without NullPointerException in finally.
 */
public class DataStreamsDemo {

    public static void main(String[] args) throws IOException {
        Path tempFile = Files.createTempFile("order-data-", ".bin");
        try {
            // Write typed binary record.
            try (DataOutputStream out = new DataOutputStream(new FileOutputStream(tempFile.toFile()))) {
                out.writeInt(101);
                out.writeDouble(1499.50);
                out.writeBoolean(true);
                out.writeUTF("PAID");
            }

            // Read back in the exact same order and types.
            try (DataInputStream in = new DataInputStream(new FileInputStream(tempFile.toFile()))) {
                int orderId = in.readInt();
                double totalAmount = in.readDouble();
                boolean paid = in.readBoolean();
                String status = in.readUTF();

                System.out.println("Read order -> id=" + orderId
                        + ", total=" + totalAmount
                        + ", paid=" + paid
                        + ", status=" + status);
            }
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }
}
