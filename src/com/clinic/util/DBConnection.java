package com.clinic.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/dental_clinic";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "MAROOSHAN"; 

    // Singleton instance
    private static DBConnection instance;
    private Connection connection;

    
    private DBConnection() {
        try {
           
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            this.connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("✅ Database connection established successfully!");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("❌ Failed to connect to database!");
            e.printStackTrace();
        }
    }

    /**
     * Get the singleton instance
     * @return DBConnection instance
     */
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

    /**
     * Get the database connection
     * @return Connection object
     */
    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                reconnect();
            }
        } catch (SQLException e) {
            System.err.println("❌ Error checking connection status!");
        }
        return connection;
    }

    /**
     * Reconnect if connection is lost
     */
    private void reconnect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("✅ Reconnected to database!");
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("❌ Reconnection failed!");
        }
    }

    /**
     * Close the database connection
     */
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✅ Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("❌ Error closing connection!");
        }
    }

    /**
     * Test the connection
     */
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