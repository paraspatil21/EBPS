package com.ebps.test;

import com.ebps.dao.UserDAO;

public class UserDAOTest {
    public static void main(String[] args) {
        UserDAO dao = new UserDAO();
        String existingUser = "user1"; // We know this exists
        String nonUser = "newuser_" + System.currentTimeMillis();

        // Check 1: Existing User
        if (dao.isUsernameTaken(existingUser)) {
            System.out.println("Test 1 Passed: Found existing user " + existingUser);
        } else {
            System.out.println("Test 1 Failed: Did not find existing user " + existingUser);
        }

        // Check 2: Non-existent User
        if (!dao.isUsernameTaken(nonUser)) {
            System.out.println("Test 2 Passed: Did not find non-existent user " + nonUser);
        } else {
            System.out.println("Test 2 Failed: Found non-existent user " + nonUser);
        }
    }
}
