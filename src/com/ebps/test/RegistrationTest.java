package com.ebps.test;

import com.ebps.dao.CustomerDAO;
import com.ebps.model.Customer;

public class RegistrationTest {
    public static void main(String[] args) {
        System.out.println("Starting Registration Test...");
        CustomerDAO dao = new CustomerDAO();

        String uniqueUser = "testuser_" + System.currentTimeMillis();
        Customer c = new Customer("Test Name", "Test Address", "1234567890", "test@test.com");

        System.out.println("Attempting to register user: " + uniqueUser);
        boolean success = dao.registerNewCustomer(c, uniqueUser, "password");

        if (success) {
            System.out.println("Registration Successful!");
        } else {
            System.out.println("Registration Failed!");
        }
    }
}
