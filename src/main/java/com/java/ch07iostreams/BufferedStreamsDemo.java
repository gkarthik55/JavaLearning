package com.java.ch07iostreams;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Demonstrates BufferedOutputStream and BufferedInputStream using the Order Management domain.
 *
 * Interview notes:
 * - Buffered streams wrap raw file streams with an in-memory buffer (default 8 KB),
 *   reducing expensive OS system calls compared to unbuffered byte-by-byte I/O.
 * - Always specify an explicit charset (e.g., UTF-8) and avoid casting raw bytes to char,
 *   which corrupts multi-byte UTF-8 characters.
 */
public class BufferedStreamsDemo {

    public static void main(String[] args) throws IOException {
        Path tempFile = Files.createTempFile("order-buffered-", ".txt");
        String payload = "Order ORD-101 confirmed for Arun Kumar";

        try {
            // Write bytes through a buffered output stream (auto-flushed on close).
            try (BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(tempFile.toFile()))) {
                out.write(payload.getBytes(StandardCharsets.UTF_8));
            }

            // Read bytes in chunks into a ByteArrayOutputStream, then decode as UTF-8.
            try (BufferedInputStream in = new BufferedInputStream(new FileInputStream(tempFile.toFile()));
                 ByteArrayOutputStream collected = new ByteArrayOutputStream()) {
                byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = in.read(buffer)) != -1) {
                    collected.write(buffer, 0, bytesRead);
                }
                System.out.println("Read content: " + new String(collected.toByteArray(), StandardCharsets.UTF_8));
            }
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }
}
