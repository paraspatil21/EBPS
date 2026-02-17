package com.ebps.ui;

import com.ebps.dao.PaymentDAO;
import com.ebps.model.Payment;
import com.ebps.model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PaymentHistoryFrame extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private PaymentDAO paymentDAO;
    private User currentUser;

    public PaymentHistoryFrame(User user) {
        this.currentUser = user;
        paymentDAO = new PaymentDAO();
        setTitle("Payment History");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full Screen
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initUI();
        refreshData();
    }

    private void initUI() {
        JPanel panel = new JPanel(new BorderLayout());
        add(panel);

        JLabel lblHeader = new JLabel("Transaction History", SwingConstants.CENTER);
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblHeader.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(lblHeader, BorderLayout.NORTH);

        String[] columns = { "Bill ID", "Customer", "Units", "Amount", "Status", "Payment Date" };
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton btnBack = new JButton("Back");
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 14));
        buttonPanel.add(btnBack);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        btnBack.addActionListener(e -> dispose());
    }

    public void refreshData() {
        model.setRowCount(0);
        List<Payment> list;

        list = paymentDAO.getDetailedPaymentHistoryByCustomerId(currentUser.getCustomerId());

        for (Payment p : list) {
            model.addRow(new Object[] {
                    p.getBillId(),
                    p.getCustomerName(),
                    p.getUnits(),
                    p.getAmount(),
                    p.getStatus(),
                    p.getPaymentDate()
            });
        }
    }
}
