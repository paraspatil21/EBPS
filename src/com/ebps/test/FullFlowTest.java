package com.ebps.test;

import com.ebps.dao.CustomerDAO;
import com.ebps.dao.UserDAO;
import com.ebps.dao.BillDAO;
import com.ebps.dao.PaymentDAO;
import com.ebps.model.Customer;
import com.ebps.model.User;
import com.ebps.model.Bill;
import com.ebps.model.Payment;
import java.util.List;

public class FullFlowTest {
    public static void main(String[] args) {
        System.out.println("Starting Full Flow Test...");

        long timestamp = System.currentTimeMillis();
        String username = "flow_user_" + timestamp;
        String password = "password";

        // 1. Registration
        System.out.println("1. Registering user: " + username);
        CustomerDAO customerDAO = new CustomerDAO();
        Customer c = new Customer("Flow User", "Flow Address", "1234567890", "flow@test.com");

        if (!customerDAO.registerNewCustomer(c, username, password)) {
            System.err.println("Registration Failed!");
            System.exit(1);
        }
        System.out.println("Registration Successful.");

        // 2. Login
        System.out.println("2. Attempting Login...");
        UserDAO userDAO = new UserDAO();
        User loggedInUser = userDAO.validateUser(username, password);

        if (loggedInUser == null) {
            System.err.println("Login Failed!");
            System.exit(1);
        }
        System.out.println("Login Successful. User ID: " + loggedInUser.getCustomerId());

        // 3. View Bills (Should be empty, but no error)
        System.out.println("3. Fetching Bills...");
        BillDAO billDAO = new BillDAO();
        List<Bill> bills = billDAO.getBillsByCustomerId(loggedInUser.getCustomerId());
        System.out.println("Bills found: " + bills.size());

        // 4. View Payments (Should be empty, but no error)
        System.out.println("4. Fetching Payment History...");
        PaymentDAO paymentDAO = new PaymentDAO();
        List<Payment> payments = paymentDAO.getPaymentHistoryByCustomerId(loggedInUser.getCustomerId());
        System.out.println("Payments found: " + payments.size());

        System.out.println("Full Flow Test Completed Successfully.");
    }
}
