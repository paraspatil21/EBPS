package com.ebps.util;

import com.ebps.dao.CustomerDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DataSeeder {

    public static void seedUsers() {
        if (getUserCount() >= 50) {
            System.out.println("Data Seeder: Users already exist. Skipping.");
            return;
        }

        System.out.println("Data Seeder: Generating 50 customers...");
        CustomerDAO customerDAO = new CustomerDAO();

        seed(customerDAO, "customer_1", "address 1", "9876543201", "user1@example.com", "user1", "pass1");
        seed(customerDAO, "customer_2", "address 2", "9876543202", "user2@example.com", "user2", "pass2");
        seed(customerDAO, "customer_3", "address 3", "9876543203", "user3@example.com", "user3", "pass3");
        seed(customerDAO, "customer_4", "address 4", "9876543204", "user4@example.com", "user4", "pass4");
        seed(customerDAO, "customer_5", "address 5", "9876543205", "user5@example.com", "user5", "pass5");
        seed(customerDAO, "customer_6", "address 6", "9876543206", "user6@example.com", "user6", "pass6");
        seed(customerDAO, "customer_7", "address 7", "9876543207", "user7@example.com", "user7", "pass7");
        seed(customerDAO, "customer_8", "address 8", "9876543208", "user8@example.com", "user8", "pass8");
        seed(customerDAO, "customer_9", "address 9", "9876543209", "user9@example.com", "user9", "pass9");
        seed(customerDAO, "customer_10", "address 10", "9876543210", "user10@example.com", "user10", "pass10");
        seed(customerDAO, "customer_11", "address 11", "9876543211", "user11@example.com", "user11", "pass11");
        seed(customerDAO, "customer_12", "address 12", "9876543212", "user12@example.com", "user12", "pass12");
        seed(customerDAO, "customer_13", "address 13", "9876543213", "user13@example.com", "user13", "pass13");
        seed(customerDAO, "customer_14", "address 14", "9876543214", "user14@example.com", "user14", "pass14");
        seed(customerDAO, "customer_15", "address 15", "9876543215", "user15@example.com", "user15", "pass15");
        seed(customerDAO, "customer_16", "address 16", "9876543216", "user16@example.com", "user16", "pass16");
        seed(customerDAO, "customer_17", "address 17", "9876543217", "user17@example.com", "user17", "pass17");
        seed(customerDAO, "customer_18", "address 18", "9876543218", "user18@example.com", "user18", "pass18");
        seed(customerDAO, "customer_19", "address 19", "9876543219", "user19@example.com", "user19", "pass19");
        seed(customerDAO, "customer_20", "address 20", "9876543220", "user20@example.com", "user20", "pass20");
        seed(customerDAO, "customer_21", "address 21", "9876543221", "user21@example.com", "user21", "pass21");
        seed(customerDAO, "customer_22", "address 22", "9876543222", "user22@example.com", "user22", "pass22");
        seed(customerDAO, "customer_23", "address 23", "9876543223", "user23@example.com", "user23", "pass23");
        seed(customerDAO, "customer_24", "address 24", "9876543224", "user24@example.com", "user24", "pass24");
        seed(customerDAO, "customer_25", "address 25", "9876543225", "user25@example.com", "user25", "pass25");
        seed(customerDAO, "customer_26", "address 26", "9876543226", "user26@example.com", "user26", "pass26");
        seed(customerDAO, "customer_27", "address 27", "9876543227", "user27@example.com", "user27", "pass27");
        seed(customerDAO, "customer_28", "address 28", "9876543228", "user28@example.com", "user28", "pass28");
        seed(customerDAO, "customer_29", "address 29", "9876543229", "user29@example.com", "user29", "pass29");
        seed(customerDAO, "customer_30", "address 30", "9876543230", "user30@example.com", "user30", "pass30");
        seed(customerDAO, "customer_31", "address 31", "9876543231", "user31@example.com", "user31", "pass31");
        seed(customerDAO, "customer_32", "address 32", "9876543232", "user32@example.com", "user32", "pass32");
        seed(customerDAO, "customer_33", "address 33", "9876543233", "user33@example.com", "user33", "pass33");
        seed(customerDAO, "customer_34", "address 34", "9876543234", "user34@example.com", "user34", "pass34");
        seed(customerDAO, "customer_35", "address 35", "9876543235", "user35@example.com", "user35", "pass35");
        seed(customerDAO, "customer_36", "address 36", "9876543236", "user36@example.com", "user36", "pass36");
        seed(customerDAO, "customer_37", "address 37", "9876543237", "user37@example.com", "user37", "pass37");
        seed(customerDAO, "customer_38", "address 38", "9876543238", "user38@example.com", "user38", "pass38");
        seed(customerDAO, "customer_39", "address 39", "9876543239", "user39@example.com", "user39", "pass39");
        seed(customerDAO, "customer_40", "address 40", "9876543240", "user40@example.com", "user40", "pass40");
        seed(customerDAO, "customer_41", "address 41", "9876543241", "user41@example.com", "user41", "pass41");
        seed(customerDAO, "customer_42", "address 42", "9876543242", "user42@example.com", "user42", "pass42");
        seed(customerDAO, "customer_43", "address 43", "9876543243", "user43@example.com", "user43", "pass43");
        seed(customerDAO, "customer_44", "address 44", "9876543244", "user44@example.com", "user44", "pass44");
        seed(customerDAO, "customer_45", "address 45", "9876543245", "user45@example.com", "user45", "pass45");
        seed(customerDAO, "customer_46", "address 46", "9876543246", "user46@example.com", "user46", "pass46");
        seed(customerDAO, "customer_47", "address 47", "9876543247", "user47@example.com", "user47", "pass47");
        seed(customerDAO, "customer_48", "address 48", "9876543248", "user48@example.com", "user48", "pass48");
        seed(customerDAO, "customer_49", "address 49", "9876543249", "user49@example.com", "user49", "pass49");
        seed(customerDAO, "customer_50", "address 50", "9876543250", "user50@example.com", "user50", "pass50");

        System.out.println("Data Seeder: Completed.");
    }

    private static void seed(CustomerDAO dao, String n, String a, String ph, String e, String u, String p) {
        if (!userExists(u)) {
            com.ebps.model.Customer c = new com.ebps.model.Customer(n, a, ph, e);
            dao.registerNewCustomer(c, u, p);
        }
    }

    private static int getUserCount() {
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement("SELECT COUNT(*) FROM users")) {
            ResultSet rs = stmt.executeQuery();
            if (rs.next())
                return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private static boolean userExists(String username) {
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement("SELECT 1 FROM users WHERE username = ?")) {
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
