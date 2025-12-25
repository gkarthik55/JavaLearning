package com.java.ch13jdbc;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Demonstrates the basic JDBC flow: Connection -> Statement -> ResultSet, reading Order Management data.
 *
 * Interview rules:
 * - Flow: get Connection, create Statement, executeQuery(), iterate ResultSet, close everything.
 * - try-with-resources closes ResultSet, Statement and Connection in reverse order, even when an exception occurs.
 * - Statement is fine for fixed SQL with no user input. For input, use PreparedStatement (see OrderInsertDemo).
 * - Read columns by name for clarity; read by index (1-based) for speed in large loops.
 */
public class OrderQueryDemo {

    public static void main(String[] args) {
        String sql = "SELECT id, customer_name, status FROM orders";

        try (Connection connection = JdbcConfig.openConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                int orderId = resultSet.getInt("id");
                String customerName = resultSet.getString("customer_name");
                String status = resultSet.getString("status");
                System.out.println("Order " + orderId + " | " + customerName + " | " + status);
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
