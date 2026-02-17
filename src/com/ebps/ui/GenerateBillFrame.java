package com.ebps.ui;

import com.ebps.model.User;
import com.ebps.model.Bill;
import javax.swing.*;
import java.awt.*;

public class GenerateBillFrame extends JFrame {
    private JTextField customerText;
    private JTextField unitsText;
    private JLabel lblTotalAmount;
    private User currentUser;
    private Runnable onRefresh;

    public GenerateBillFrame() {
        this(null);
    }

    public GenerateBillFrame(User user) {
        this(user, null);
    }

    public GenerateBillFrame(User user, Runnable onRefresh) {
        this.currentUser = user;
        this.onRefresh = onRefresh;
        setTitle("Generate Bill");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full Screen
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initUI();
        if (currentUser != null) {
            customerText.setText(currentUser.getUsername());
        }
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        add(mainPanel);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout(10, 10));
        contentPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Bill Generation",
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
                javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new Font("Segoe UI", Font.BOLD, 18), Color.BLACK));
        mainPanel.add(contentPanel);

        // Fields Panel
        JPanel fieldsPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        JLabel lblCustomer = new JLabel("Customer:");
        lblCustomer.setFont(new Font("Segoe UI", Font.BOLD, 14));
        fieldsPanel.add(lblCustomer);

        customerText = new JTextField();
        customerText.setFont(new Font("Segoe UI", Font.BOLD, 14));
        customerText.setEditable(false);
        fieldsPanel.add(customerText);

        JLabel lblUnits = new JLabel("Units:");
        lblUnits.setFont(new Font("Segoe UI", Font.BOLD, 14));
        fieldsPanel.add(lblUnits);

        unitsText = new JTextField();
        unitsText.setFont(new Font("Segoe UI", Font.BOLD, 14));
        fieldsPanel.add(unitsText);

        JLabel lblTotal = new JLabel("Total Amount:");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 14));
        fieldsPanel.add(lblTotal);

        lblTotalAmount = new JLabel("0.0");
        lblTotalAmount.setFont(new Font("Segoe UI", Font.BOLD, 16));
        fieldsPanel.add(lblTotalAmount);

        contentPanel.add(fieldsPanel, BorderLayout.CENTER);

        // Buttons Panel
        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton btnCalculate = new JButton("Calculate");
        btnCalculate.setFont(new Font("Segoe UI", Font.BOLD, 14));
        buttonPanel.add(btnCalculate);

        JButton btnGenerate = new JButton("Generate Bill");
        btnGenerate.setFont(new Font("Segoe UI", Font.BOLD, 14));
        buttonPanel.add(btnGenerate);

        JButton btnBack = new JButton("Back");
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 14));
        buttonPanel.add(btnBack);

        contentPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Actions
        btnCalculate.addActionListener(e -> calculateAmount());
        btnGenerate.addActionListener(e -> generateBill());
        btnBack.addActionListener(e -> dispose());
    }

    private void calculateAmount() {
        try {
            String unitsRaw = unitsText.getText().trim();
            if (unitsRaw.isEmpty())
                return;
            double units = Double.parseDouble(unitsRaw);
            if (units < 0) {
                JOptionPane.showMessageDialog(this, "units must be positive.");
                return;
            }
            double amount = Bill.calculateBill(units);
            lblTotalAmount.setText(String.format("%.2f", amount));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "invalid units format");
        }
    }

    private void generateBill() {
        if (currentUser == null) {
            JOptionPane.showMessageDialog(this, "Session Error: No User Logged In");
            return;
        }

        try {
            String unitsRaw = unitsText.getText().trim();
            if (unitsRaw.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter units");
                return;
            }
            double units = Double.parseDouble(unitsRaw);
            if (units < 0) {
                JOptionPane.showMessageDialog(this, "units must be positive.");
                return;
            }

            // Calculate and Round to 2 decimal places (Master Integration Formula)
            double amount = Bill.calculateBill(units);
            double finalAmount = Math.round(amount * 100.0) / 100.0;

            int customerId = currentUser.getCustomerId();

            // Create Bill object for DB insertion
            Bill bill = new Bill();
            bill.setCustomerId(customerId);
            bill.setUnits(units);
            bill.setAmount(finalAmount);
            bill.setStatus("unpaid");

            // Insert into Database (ACID compliant via BillDAO)
            com.ebps.dao.BillDAO billDAO = new com.ebps.dao.BillDAO();
            if (billDAO.addBill(bill)) {
                JOptionPane.showMessageDialog(this, "Bill Generated Successfully!\nBill ID: " + bill.getBillId());

                // Immediately refresh View Bills (Master Synchronization)
                if (onRefresh != null) {
                    onRefresh.run();
                }
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to generate bill.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "invalid units format");
        } catch (java.sql.SQLException e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
