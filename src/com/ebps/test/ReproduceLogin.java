package com.ebps.test;

import com.ebps.dao.UserDAO;
import com.ebps.model.User;

public class ReproduceLogin {
    public static void main(String[] args) {
        System.out.println("Starting Login Reproduction...");
        UserDAO dao = new UserDAO();
        try {
            User user = dao.validateUser("user1", "pass1");
            if (user != null) {
                System.out.println("Login SUCCESS: " + user.getUsername());
            } else {
                System.out.println("Login FAILED");
            }
        } catch (Exception e) {
            System.out.println("Login EXCEPTION");
            e.printStackTrace();
        }
    }
}
