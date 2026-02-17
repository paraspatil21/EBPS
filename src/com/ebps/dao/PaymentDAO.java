package com.ebps.dao;

import com.ebps.model.Payment;
import com.ebps.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {

    public boolean processPayment(com.ebps.model.Payment payment, com.ebps.model.Bill bill) {
        String insertBillSql = "INSERT INTO bill (customer_id, units, amount, bill_date, status) VALUES (?, ?, ?, CURDATE(), 'paid')";
        String updateBillSql = "UPDATE bill SET status = 'paid' WHERE bill_id = ?";
        String insertPaymentSql = "INSERT INTO payment (payment_id, bill_id, payment_date, amount, bank, status) VALUES (?, ?, NOW(), ?, ?, 'success')";

        Connection conn = null;
        try {
            conn = com.ebps.util.DBConnection.getConnection();
            conn.setAutoCommit(false);

            int billId = bill.getBillId();

            // Scenario 1: New Bill (Bill ID is 0 or less)
            if (billId <= 0) {
                try (PreparedStatement bStmt = conn.prepareStatement(insertBillSql, Statement.RETURN_GENERATED_KEYS)) {
                    bStmt.setInt(1, bill.getCustomerId());
                    bStmt.setDouble(2, bill.getUnits());
                    bStmt.setDouble(3, bill.getAmount());
                    bStmt.executeUpdate();

                    try (ResultSet rs = bStmt.getGeneratedKeys()) {
                        if (rs.next()) {
                            billId = rs.getInt(1);
                            bill.setBillId(billId);
                        }
                    }
                }
            }
            // Scenario 2: Existing Bill (Update status to paid)
            else {
                // Check if already paid
                String checkSql = "SELECT status FROM bill WHERE bill_id = ? FOR UPDATE";
                try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
                    checkStmt.setInt(1, billId);
                    try (ResultSet rs = checkStmt.executeQuery()) {
                        if (rs.next()) {
                            if ("paid".equalsIgnoreCase(rs.getString("status"))) {
                                conn.rollback();
                                return false;
                            }
                        }
                    }
                }

                try (PreparedStatement uStmt = conn.prepareStatement(updateBillSql)) {
                    uStmt.setInt(1, billId);
                    uStmt.executeUpdate();
                }
            }

            // Insert Payment record
            try (PreparedStatement pStmt = conn.prepareStatement(insertPaymentSql)) {
                pStmt.setString(1, payment.getPaymentId());
                pStmt.setInt(2, billId);
                pStmt.setDouble(3, payment.getAmount());
                pStmt.setString(4, payment.getBank());
                pStmt.executeUpdate();
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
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
        return false;
    }

    public List<Payment> getPaymentHistory() {
        String sql = "SELECT p.payment_id, p.bill_id, c.name as customer_name, b.units, b.amount, b.status, p.payment_date, p.bank "
                +
                "FROM payment p " +
                "INNER JOIN bill b ON p.bill_id = b.bill_id " +
                "JOIN customer c ON b.customer_id = c.customer_id " +
                "ORDER BY p.payment_date DESC";
        return getDetailedPaymentsByQuery(sql, null);
    }

    public List<Payment> getPaymentHistoryByCustomerId(int customerId) {
        String sql = "SELECT p.payment_id, p.bill_id, c.name as customer_name, b.units, b.amount, b.status, p.payment_date, p.bank "
                +
                "FROM payment p " +
                "INNER JOIN bill b ON p.bill_id = b.bill_id " +
                "JOIN customer c ON b.customer_id = c.customer_id " +
                "WHERE b.customer_id = ? " +
                "ORDER BY p.payment_date DESC";
        return getDetailedPaymentsByQuery(sql, customerId);
    }

    public List<Payment> getDetailedPaymentHistoryByCustomerId(int customerId) {
        String sql = "SELECT p.payment_id, p.bill_id, c.name as customer_name, b.units, b.amount, b.status, p.payment_date, p.bank "
                +
                "FROM payment p " +
                "INNER JOIN bill b ON p.bill_id = b.bill_id " +
                "JOIN customer c ON b.customer_id = c.customer_id " +
                "WHERE b.customer_id = ? AND b.status = 'paid' " +
                "ORDER BY p.payment_date DESC";
        return getDetailedPaymentsByQuery(sql, customerId);
    }

    private List<Payment> getDetailedPaymentsByQuery(String sql, Integer customerId) {
        List<Payment> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (customerId != null) {
                stmt.setInt(1, customerId);
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Payment p = new Payment();
                    p.setPaymentId(rs.getString("payment_id"));
                    p.setBillId(rs.getInt("bill_id"));
                    p.setCustomerName(rs.getString("customer_name"));
                    p.setUnits(rs.getDouble("units"));
                    p.setAmount(rs.getDouble("amount"));
                    p.setStatus(rs.getString("status"));
                    p.setPaymentDate(rs.getTimestamp("payment_date"));
                    p.setBank(rs.getString("bank"));
                    list.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
