package com.java.ch13jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Shared connection settings for the JDBC demos (Order Management).
 *
 * Settings come from environment variables so that no password is stored in source code:
 * - JDBC_URL      (default jdbc:mysql://localhost:3306/orders_db)
 * - JDBC_USER     (default root)
 * - JDBC_PASSWORD (required)
 *
 * The demos expect this table (MySQL syntax):
 * <pre>
 * CREATE TABLE orders (
 *     id            INT PRIMARY KEY,
 *     customer_name VARCHAR(100) NOT NULL,
 *     status        VARCHAR(20)  NOT NULL
 * );
 * </pre>
 *
 * Interview rules:
 * - JDBC 4+ auto-registers any driver found on the classpath, so Class.forName("...Driver") is not needed.
 * - The JDBC API ships with the JDK; the vendor driver (for example MySQL Connector/J) must be on the classpath.
 */
final class JdbcConfig {

    private JdbcConfig() {
    }

    static Connection openConnection() throws SQLException {
        String url = valueOrDefault("JDBC_URL", "jdbc:mysql://localhost:3306/orders_db");
        String user = valueOrDefault("JDBC_USER", "root");
        String password = System.getenv("JDBC_PASSWORD");
        if (password == null) {
            throw new SQLException("Set the JDBC_PASSWORD environment variable before running this demo");
        }
        return DriverManager.getConnection(url, user, password);
    }

    private static String valueOrDefault(String name, String defaultValue) {
        String value = System.getenv(name);
        return (value == null || value.isEmpty()) ? defaultValue : value;
    }
}
