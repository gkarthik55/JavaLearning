package com.java.ch07iostreams;

import java.util.Scanner;

/**
 * Demonstrates reading typed input with Scanner and fixing the classic nextInt() + nextLine()
 * pitfall using Employee Management input.
 *
 * Interview pitfall:
 * nextInt(), nextDouble(), nextLong(), next(), etc. do NOT consume the trailing newline.
 * Calling nextLine() immediately afterward returns an empty string ("").
 * Fix: either call nextLine() once to consume the newline, or read every line with nextLine()
 * and parse numbers via Integer.parseInt().
 */
public class ScannerInputDemo {

    public static void main(String[] args) {
        // Using a String source so this demo runs non-interactively.
        // For console input, replace the String with System.in.
        String simulatedInput = "101\nArun Kumar\n";

        // 1. Pitfall: nextLine() reads only the leftover newline after nextInt().
        try (Scanner scanner = new Scanner(simulatedInput)) {
            int employeeId = scanner.nextInt();
            String skippedName = scanner.nextLine(); // reads ""
            System.out.println("Pitfall -> id=" + employeeId + ", name=\"" + skippedName + "\"");
        }

        // 2. Fix: consume the trailing newline before calling nextLine().
        try (Scanner scanner = new Scanner(simulatedInput)) {
            int employeeId = scanner.nextInt();
            scanner.nextLine(); // consume trailing newline
            String employeeName = scanner.nextLine();
            System.out.println("Fixed   -> id=" + employeeId + ", name=\"" + employeeName + "\"");
        }
    }
}
