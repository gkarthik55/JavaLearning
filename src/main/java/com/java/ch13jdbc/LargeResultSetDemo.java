package com.java.ch13jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Demonstrates reading millions of orders without running out of memory.
 *
 * Interview rules:
 * - Do not load all rows into a List. Process each row inside the ResultSet loop and discard it.
 * - setFetchSize() is a hint for how many rows the driver fetches per round trip. Set it BEFORE executeQuery().
 * - MySQL Connector/J loads the whole result set by default. To fetch in batches, add useCursorFetch=true
 *   to the URL and set a fetch size; or use setFetchSize(Integer.MIN_VALUE) to stream one row at a time.
 * - Also select only the needed columns, filter in SQL, and prefer pagination or batch jobs for very large exports.
 */
public class LargeResultSetDemo {

    private static final int FETCH_SIZE = 5000;

    public static void main(String[] args) {
        String sql = "SELECT id, customer_name, status FROM orders";

        try (Connection connection = JdbcConfig.openConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setFetchSize(FETCH_SIZE);

            long processedOrders = 0;
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    resultSet.getInt(1); // process the row here; nothing is kept in memory
                    processedOrders++;
                }
            }
            System.out.println("Fetch size: " + FETCH_SIZE + ", orders processed: " + processedOrders);
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
