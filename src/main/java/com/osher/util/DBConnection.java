package com.osher.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // We assume the DB will run on localhost:3306 without a password for XAMPP defaults, change if necessary
    private static final String URL = "jdbc:mysql://localhost:3306/project_osher";
    private static final String USER = "root";
    private static final String PASSWORD = "SCOTT@sql18";

    // Load JDBC Driver once
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Fatal Error: Could not locate MySQL JDBC Driver.");
            e.printStackTrace();
        }
    }

    /**
     * Get a connection configured for default behavior (auto-commit true).
     * For manual transactions, use connection.setAutoCommit(false).
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
