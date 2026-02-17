package com.ebps.dao;

import com.ebps.model.Customer;
import com.ebps.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    // Enhanced Validations and Error Handling
    public boolean addCustomer(Customer customer) {
        if (customer == null ||
                customer.getName() == null || customer.getName().isEmpty() ||
                customer.getPhone() == null || customer.getPhone().isEmpty()) {
            System.err.println("Validation Failed: Name and Phone are required.");
            return false;
        }

        String sql = "INSERT INTO customer (name, address, phone, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, customer.getName());
            stmt.setString(2, customer.getAddress());
            stmt.setString(3, customer.getPhone());
            stmt.setString(4, customer.getEmail());

            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // New: Transactional Registration (Customer + User)
    public boolean registerNewCustomer(Customer customer, String username, String password) {
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // Start Transaction

            // 1. Insert Customer
            String custSql = "INSERT INTO customer (name, address, phone, email) VALUES (?, ?, ?, ?)";
            int customerId = -1;

            try (PreparedStatement custStmt = conn.prepareStatement(custSql, Statement.RETURN_GENERATED_KEYS)) {
                custStmt.setString(1, customer.getName());
                custStmt.setString(2, customer.getAddress());
                custStmt.setString(3, customer.getPhone());
                custStmt.setString(4, customer.getEmail());

                int rows = custStmt.executeUpdate();
                if (rows == 0) {
                    throw new SQLException("Creating customer failed, no rows affected.");
                }

                try (ResultSet generatedKeys = custStmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        customerId = generatedKeys.getInt(1);
                    } else {
                        throw new SQLException("Creating customer failed, no ID obtained.");
                    }
                }
            }

            // 2. Insert User (Table: users)
            String userSql = "INSERT INTO users (username, password, customer_id) VALUES (?, ?, ?)";
            try (PreparedStatement userStmt = conn.prepareStatement(userSql)) {
                userStmt.setString(1, username);
                userStmt.setString(2, password);
                userStmt.setInt(3, customerId);

                userStmt.executeUpdate();
            }

            conn.commit(); // Commit Transaction
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback(); // Rollback on error
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            return false;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public List<Customer> getAllCustomers() {
        List<Customer> list = new ArrayList<>();
        String sql = "SELECT * FROM customer";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Customer c = new Customer();
                c.setCustomerId(rs.getInt("customer_id"));
                c.setName(rs.getString("name"));
                c.setAddress(rs.getString("address"));
                c.setPhone(rs.getString("phone"));
                c.setEmail(rs.getString("email"));
                list.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Customer> searchCustomers(String name) {
        List<Customer> list = new ArrayList<>();
        String sql = "SELECT * FROM customer WHERE name LIKE ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + name + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Customer c = new Customer();
                    c.setCustomerId(rs.getInt("customer_id"));
                    c.setName(rs.getString("name"));
                    c.setAddress(rs.getString("address"));
                    c.setPhone(rs.getString("phone"));
                    c.setEmail(rs.getString("email"));
                    list.add(c);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean deleteCustomer(int customerId) {
        // First check if customer has any unpaid bills
        String checkSql = "SELECT COUNT(*) FROM bill WHERE customer_id = ? AND status = 'unpaid'";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {

            checkStmt.setInt(1, customerId);
            try (ResultSet rs = checkStmt.executeQuery()) {
                if (rs.next() && rs.getInt(1) > 0) {
                    return false; // Cannot delete if unpaid bills exist
                }
            }

            // Delete associated Data (Bills, Payments, User) or use Integrity Layout
            // App_user check:
            String delUser = "DELETE FROM users WHERE customer_id = ?";
            try (PreparedStatement delUserStmt = conn.prepareStatement(delUser)) {
                delUserStmt.setInt(1, customerId);
                delUserStmt.executeUpdate();
            }

            String updateSql = "DELETE FROM customer WHERE customer_id = ?";
            try (PreparedStatement delStmt = conn.prepareStatement(updateSql)) {
                delStmt.setInt(1, customerId);
                return delStmt.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
