package com.java.ch07iostreams;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

/**
 * Demonstrates line-based input using BufferedReader using Employee Management input.
 *
 * Interview comparison (BufferedReader vs. Scanner):
 * - BufferedReader reads full lines quickly (larger buffer, synchronized), no token-newline trap,
 *   but you parse numbers manually (Integer.parseInt).
 * - Scanner offers built-in parsing (nextInt, nextDouble) with smaller buffer and regex overhead.
 */
public class BufferedReaderInputDemo {

    public static void main(String[] args) throws IOException {
        // Using StringReader so this demo runs non-interactively.
        // For console input, use: new BufferedReader(new InputStreamReader(System.in))
        String simulatedInput = "101\nArun Kumar\n";

        try (BufferedReader reader = new BufferedReader(new StringReader(simulatedInput))) {
            int employeeId = Integer.parseInt(reader.readLine().trim());
            String employeeName = reader.readLine();

            System.out.println("Employee ID: " + employeeId + ", Name: " + employeeName);
        }
    }
}
