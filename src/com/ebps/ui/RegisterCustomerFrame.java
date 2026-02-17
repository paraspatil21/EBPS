package com.ebps.ui;

import com.ebps.dao.CustomerDAO;
import com.ebps.dao.UserDAO;
import com.ebps.model.Customer;

import javax.swing.*;
import java.awt.*;

public class RegisterCustomerFrame extends JFrame {
    private JTextField nameText, addressText, phoneText, emailText;
    private JTextField usernameText;
    private JPasswordField passwordText;
    private CustomerDAO customerDAO;
    private UserDAO userDAO;

    public RegisterCustomerFrame() {
        customerDAO = new CustomerDAO();
        userDAO = new UserDAO();
        setTitle("register new account");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        add(mainPanel);

        // Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout(10, 10));
        contentPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "customer registration",
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
                javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new Font("Segoe UI", Font.BOLD, 18), Color.BLACK));

        mainPanel.add(contentPanel);

        // Fields Panel
        JPanel fieldsPanel = new JPanel(new GridLayout(6, 2, 10, 10));

        addFormField(fieldsPanel, "full name:", nameText = new JTextField(20));
        addFormField(fieldsPanel, "address:", addressText = new JTextField(20));
        addFormField(fieldsPanel, "phone:", phoneText = new JTextField(20));
        addFormField(fieldsPanel, "email:", emailText = new JTextField(20));
        addFormField(fieldsPanel, "username:", usernameText = new JTextField(20));

        JLabel lblPass = new JLabel("password:");
        lblPass.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblPass.setForeground(Color.BLACK);
        fieldsPanel.add(lblPass);

        passwordText = new JPasswordField(20);
        passwordText.setFont(new Font("Segoe UI", Font.BOLD, 14));
        passwordText.setForeground(Color.BLACK);
        fieldsPanel.add(passwordText);

        contentPanel.add(fieldsPanel, BorderLayout.CENTER);

        // Buttons Panel
        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton btnRegister = new JButton("register");
        btnRegister.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRegister.setForeground(Color.BLACK);
        buttonPanel.add(btnRegister);

        JButton btnBack = new JButton("back to login");
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnBack.setForeground(Color.BLACK);
        buttonPanel.add(btnBack);

        contentPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Actions
        btnRegister.addActionListener(e -> register());
        btnBack.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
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

    private void register() {
        String name = nameText.getText().trim();
        String address = addressText.getText().trim();
        String phone = phoneText.getText().trim();
        String email = emailText.getText().trim();
        String user = usernameText.getText().trim().toLowerCase();
        String pass = new String(passwordText.getPassword()).toLowerCase();

        if (name.isEmpty() || phone.isEmpty() || user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "name, phone, username and password are required!", "error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Basic Validations
        if (!email.isEmpty() && !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            JOptionPane.showMessageDialog(this, "invalid email format", "error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!phone.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "phone must contain only digits", "error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if username taken
        if (userDAO.isUsernameTaken(user)) {
            JOptionPane.showMessageDialog(this, "username already exists!", "error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Customer customer = new Customer(name, address, phone, email);
        try {
            if (customerDAO.registerNewCustomer(customer, user, pass)) {
                JOptionPane.showMessageDialog(this, "registration successful! please login.");
                dispose();
                new LoginFrame().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "registration failed. please check logs.", "error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "error during registration: " + ex.getMessage(), "error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
