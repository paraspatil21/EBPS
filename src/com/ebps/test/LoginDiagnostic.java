package com.ebps.test;

import com.ebps.util.DBConnection;
import com.ebps.dao.UserDAO;
import com.ebps.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDiagnostic {
    public static void main(String[] args) {
        System.out.println("=== Login Diagnostic Tool ===");

        // 1. Check Database Content
        System.out.println("\n[1] Checking 'users' table content:");
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement("SELECT * FROM users LIMIT 5")) {

            ResultSet rs = stmt.executeQuery();
            boolean hasUsers = false;
            while (rs.next()) {
                hasUsers = true;
                System.out.printf(" - ID: %d | User: %s | Pass: %s | CustID: %d%n",
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getInt("customer_id"));
            }
            if (!hasUsers)
                System.out.println(" -> TABLE IS EMPTY!");

        } catch (SQLException e) {
            System.out.println(" -> SQL/Connection Error: " + e.getMessage());
            e.printStackTrace();
            return;
        }

        // 2. Test UserDAO Validation
        System.out.println("\n[2] Testing UserDAO.validateUser():");
        UserDAO dao = new UserDAO();

        testLogin(dao, "user1", "pass1");
        testLogin(dao, "user2", "pass2");
        testLogin(dao, "User1", "Pass1"); // Should work because DAO lowercases
        testLogin(dao, "nonexistent", "1234");

        System.out.println("\n=== End Diagnostic ===");
    }

    private static void testLogin(UserDAO dao, String u, String p) {
        System.out.printf("Testing [%s] / [%s] -> ", u, p);
        User user = dao.validateUser(u, p);
        if (user != null) {
            System.out.println("SUCCESS");
        } else {
            System.out.println("FAILED");
        }
    }
}
