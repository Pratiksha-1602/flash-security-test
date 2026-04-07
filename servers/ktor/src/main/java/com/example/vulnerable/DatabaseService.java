package com.example.vulnerable;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

/**
 * Database service with intentional SQL injection vulnerabilities.
 */
public class DatabaseService {

    // CWE-798: Hardcoded database credentials
    private static final String DB_URL = "jdbc:mysql://localhost:3306/appdb";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "root123";

    // CWE-89: SQL Injection - user input concatenated directly into SQL query
    public ResultSet findUserByName(String username) throws SQLException {
        Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        Statement stmt = conn.createStatement();
        String query = "SELECT * FROM users WHERE username = '" + username + "'";
        return stmt.executeQuery(query);
    }

    // CWE-89: SQL Injection in search
    public ResultSet searchProducts(String searchTerm, String category) throws SQLException {
        Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        Statement stmt = conn.createStatement();
        String query = "SELECT * FROM products WHERE name LIKE '%" + searchTerm
                + "%' AND category = '" + category + "' ORDER BY price";
        return stmt.executeQuery(query);
    }

    // CWE-89: SQL Injection in DELETE
    public void deleteUser(String userId) throws SQLException {
        Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        Statement stmt = conn.createStatement();
        String query = "DELETE FROM users WHERE id = " + userId;
        stmt.executeUpdate(query);
    }

    // CWE-89: Authentication bypass via SQL injection
    public boolean authenticate(String username, String password) throws SQLException {
        Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        Statement stmt = conn.createStatement();
        String query = "SELECT * FROM users WHERE username = '" + username
                + "' AND password = '" + password + "'";
        ResultSet rs = stmt.executeQuery(query);
        return rs.next();
    }
}
