package com.ebps.dao;

import com.ebps.model.Bill;
import com.ebps.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BillDAO {

    public boolean addBill(Bill bill) throws SQLException {
        String sql = "INSERT INTO bill (customer_id, units, amount, bill_date, status) VALUES (?, ?, ?, CURDATE(), 'unpaid')";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // Start Transaction

            try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                stmt.setInt(1, bill.getCustomerId());
                stmt.setDouble(2, bill.getUnits());
                stmt.setDouble(3, bill.getAmount());

                int rows = stmt.executeUpdate();
                if (rows > 0) {
                    try (ResultSet rs = stmt.getGeneratedKeys()) {
                        if (rs.next()) {
                            bill.setBillId(rs.getInt(1));
                        }
                    }
                    conn.commit(); // Commit Transaction
                    return true;
                }
            }
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback(); // Rollback on Error
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e; // Rethrow to show in UI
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

    public boolean updateBillStatus(int billId, String status) {
        String sql = "UPDATE bill SET status = ? WHERE bill_id = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, billId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Bill> getAllBills() {
        return getBillsByQuery("SELECT b.*, c.name FROM bill b JOIN customer c ON b.customer_id = c.customer_id", null);
    }

    public List<Bill> getBillsByStatus(String status) {
        String sql = "SELECT b.*, c.name FROM bill b JOIN customer c ON b.customer_id = c.customer_id WHERE b.status = ?";
        return getBillsByQuery(sql, status);
    }

    // New Method for Customer View
    public List<Bill> getBillsByCustomerId(int customerId) {
        String sql = "SELECT b.*, c.name FROM bill b JOIN customer c ON b.customer_id = c.customer_id WHERE b.customer_id = ?";
        return getBillsByQuery(sql, customerId);
    }

    public List<Bill> getBillsByQuery(String sql, Object param) {
        List<Bill> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (param != null) {
                if (param instanceof String) {
                    stmt.setString(1, (String) param);
                } else if (param instanceof Integer) {
                    stmt.setInt(1, (Integer) param);
                }
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Bill b = new Bill();
                    b.setBillId(rs.getInt("bill_id"));
                    b.setCustomerId(rs.getInt("customer_id"));
                    b.setUnits(rs.getDouble("units"));
                    b.setAmount(rs.getDouble("amount"));
                    b.setBillDate(rs.getDate("bill_date"));
                    b.setStatus(rs.getString("status"));
                    b.setCustomerName(rs.getString("name"));
                    list.add(b);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean deleteUnpaidBill(int billId) {
        String sql = "DELETE FROM bill WHERE bill_id = ? AND status = 'Unpaid'";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, billId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
