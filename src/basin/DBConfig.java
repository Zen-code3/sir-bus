package basin;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Simple database configuration / helper for getting a JDBC connection.
 *
 * Adjust the URL, USERNAME and PASSWORD constants to match your database.
 *
 * Example database (MySQL):
 *
 *   CREATE DATABASE basin_db;
 *   USE basin_db;
 *
 *   CREATE TABLE users (
 *       id INT AUTO_INCREMENT PRIMARY KEY,
 *       username VARCHAR(100) NOT NULL UNIQUE,
 *       email VARCHAR(150) NOT NULL UNIQUE,
 *       password VARCHAR(255) NOT NULL
 *   );
 */
public class DBConfig {

    // Change these to match your MySQL server configuration
    private static final String URL = "jdbc:mysql://localhost:3306/basin_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    /**
     * Returns a new JDBC connection.
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}

