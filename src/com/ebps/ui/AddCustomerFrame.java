package com.ebps.ui;

import com.ebps.dao.CustomerDAO;
import com.ebps.model.Customer;

import javax.swing.*;
import java.awt.*;

public class AddCustomerFrame extends JFrame {
    private JTextField nameText, addressText, phoneText, emailText;
    private CustomerDAO customerDAO;

    public AddCustomerFrame() {
        customerDAO = new CustomerDAO();
        setTitle("add customer");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full Screen
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Close only this window

        initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        add(mainPanel);

        // Use a vertically oriented Box or JPanel to hold Fields and Buttons
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout(10, 10)); // Gap
        contentPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "customer details",
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
                javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new Font("Segoe UI", Font.BOLD, 18), Color.BLACK));

        mainPanel.add(contentPanel);

        // Fields Panel
        JPanel fieldsPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        addFormField(fieldsPanel, "name:", nameText = new JTextField(20));
        addFormField(fieldsPanel, "address:", addressText = new JTextField(20));
        addFormField(fieldsPanel, "phone:", phoneText = new JTextField(20));
        addFormField(fieldsPanel, "email:", emailText = new JTextField(20));

        contentPanel.add(fieldsPanel, BorderLayout.CENTER);

        // Buttons Panel
        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton btnSave = new JButton("save");
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSave.setForeground(Color.BLACK);
        buttonPanel.add(btnSave);

        JButton btnReset = new JButton("reset");
        btnReset.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnReset.setForeground(Color.BLACK);
        buttonPanel.add(btnReset);

        JButton btnBack = new JButton("back");
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnBack.setForeground(Color.BLACK);
        buttonPanel.add(btnBack);

        contentPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Actions
        btnSave.addActionListener(e -> saveCustomer());
        btnReset.addActionListener(e -> resetFields());
        btnBack.addActionListener(e -> dispose());
    }

    private void addFormField(JPanel panel, String labelText, JTextField textField) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(Color.BLACK);
        panel.add(label);

        textField.setFont(new Font("Segoe UI", Font.BOLD, 14));
        textField.setForeground(Color.BLACK);
        panel.add(textField);
    }

    private void saveCustomer() {
        String name = nameText.getText().trim();
        String address = addressText.getText().trim();
        String phone = phoneText.getText().trim();
        String email = emailText.getText().trim();

        if (name.isEmpty() || address.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "all fields are required!", "error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Basic email validation
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            JOptionPane.showMessageDialog(this, "invalid email format", "error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Basic phone validation (digits only)
        if (!phone.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "phone must contain only digits", "error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Customer customer = new Customer(name, address, phone, email);
        if (customerDAO.addCustomer(customer)) {
            JOptionPane.showMessageDialog(this, "customer added successfully!");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "error adding customer.", "error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetFields() {
        nameText.setText("");
        addressText.setText("");
        phoneText.setText("");
        emailText.setText("");
    }
}
