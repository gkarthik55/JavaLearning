package com.java.ch13jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Demonstrates inserting an order with PreparedStatement.
 *
 * Interview rules:
 * - Never build SQL by concatenating input, such as "... VALUES (" + id + ", '" + name + "')".
 *   A name like  x'); DROP TABLE orders; --  becomes part of the SQL (SQL injection).
 * - PreparedStatement sends the SQL and the values separately, so values are never executed as SQL.
 *   It can also be precompiled and reused by the database.
 * - Parameter indexes start at 1. executeUpdate() returns the number of affected rows.
 */
public class OrderInsertDemo {

    public static void main(String[] args) {
        String sql = "INSERT INTO orders (id, customer_name, status) VALUES (?, ?, ?)";

        try (Connection connection = JdbcConfig.openConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, 1001);
            statement.setString(2, "Arun");
            statement.setString(3, "NEW");

            int rowsAffected = statement.executeUpdate();
            System.out.println("Rows affected: " + rowsAffected);
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
