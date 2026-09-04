package com.clinic.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            System.getenv().getOrDefault(
                    "DB_URL",
                    "jdbc:mysql://localhost:3306/dental_clinic"
            );

    private static final String USERNAME =
            System.getenv().getOrDefault("DB_USERNAME", "root");

    private static final String PASSWORD =
            System.getenv("DB_PASSWORD");

    private static DBConnection instance;
    private Connection connection;

    private DBConnection() {
        try {
            if (PASSWORD == null || PASSWORD.isBlank()) {
                throw new IllegalStateException(
                        "DB_PASSWORD environment variable is not configured."
                );
            }

            Class.forName("com.mysql.cj.jdbc.Driver");

            this.connection = DriverManager.getConnection(
                    URL,
                    USERNAME,
                    PASSWORD
            );

            System.out.println("Database connection established successfully!");

        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            e.printStackTrace();

        } catch (SQLException e) {
            System.err.println("Failed to connect to database!");
            e.printStackTrace();

        } catch (IllegalStateException e) {
            System.err.println("Database configuration error!");
            System.err.println(e.getMessage());
        }
    }

    public static DBConnection getInstance() {
        if (instance == null) {
            synchronized (DBConnection.class) {
                if (instance == null) {
                    instance = new DBConnection();
                }
            }
        }

        return instance;
    }

    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                reconnect();
            }
        } catch (SQLException e) {
            System.err.println("Error checking connection status!");
        }

        return connection;
    }

    private void reconnect() {
        try {
            if (PASSWORD == null || PASSWORD.isBlank()) {
                System.err.println("DB_PASSWORD environment variable is not configured!");
                return;
            }

            Class.forName("com.mysql.cj.jdbc.Driver");

            this.connection = DriverManager.getConnection(
                    URL,
                    USERNAME,
                    PASSWORD
            );

            System.out.println("Reconnected to database!");

        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Reconnection failed!");
            e.printStackTrace();
        }
    }

    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing connection!");
        }
    }

    public static void testConnection() {
        DBConnection db = DBConnection.getInstance();

        if (db.getConnection() != null) {
            System.out.println("Connection test PASSED!");
        } else {
            System.err.println("Connection test FAILED!");
        }
    }

    public static void main(String[] args) {
        DBConnection.testConnection();
    }
}