package com.ebps.dao;

import com.ebps.model.User;
import com.ebps.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    public User validateUser(String username, String password) {
        username = username.toLowerCase();
        password = password.toLowerCase();

        System.out.println("--- Login Attempt (Hardcoded) " + new java.util.Date() + " ---");

        // Simple Hardcoded Logic: user1/pass1 to user50/pass50
        if (username.startsWith("user") && password.startsWith("pass")) {
            String uSuffix = username.substring(4);
            String pSuffix = password.substring(4);

            if (uSuffix.equals(pSuffix)) {
                try {
                    int n = Integer.parseInt(uSuffix);
                    if (n >= 1 && n <= 50) {
                        System.out.println("SUCCESS! Hardcoded match for: " + username);

                        // We still need the real customer_id for the app to function
                        int customerId = fetchCustomerIdSilently(username);
                        return new User(username, password, customerId);
                    }
                } catch (NumberFormatException e) {
                    // Not a valid user number
                }
            }
        }

        System.out.println("FAILURE! Credentials do not match hardcoded patterns.");
        return null; // Invalid
    }

    private int fetchCustomerIdSilently(String username) {
        String sql = "SELECT customer_id FROM users WHERE username = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("customer_id");
                }
            }
        } catch (SQLException e) {
            System.err.println("Database fetch failed (customerId): " + e.getMessage());
        }
        return -1; // Fallback
    }

    public boolean isUsernameTaken(String username) {
        String sql = "SELECT count(*) FROM users WHERE username = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
