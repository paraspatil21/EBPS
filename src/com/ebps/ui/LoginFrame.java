package com.ebps.ui;

import com.ebps.dao.UserDAO;
import com.ebps.model.User;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private JTextField userText;
    private JPasswordField passwordText;
    private UserDAO userDAO;

    public LoginFrame() {
        userDAO = new UserDAO();
        setTitle("Electricity Bill Payment System - Login");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full Screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        add(mainPanel);

        // Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout(10, 10));
        contentPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Login",
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
                javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new Font("Segoe UI", Font.BOLD, 18), Color.BLACK));

        mainPanel.add(contentPanel);

        // Fields Panel
        JPanel fieldsPanel = new JPanel(new GridLayout(2, 2, 10, 10));

        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        fieldsPanel.add(userLabel);

        userText = new JTextField(20);
        userText.setFont(new Font("Segoe UI", Font.BOLD, 14));
        fieldsPanel.add(userText);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        fieldsPanel.add(passwordLabel);

        passwordText = new JPasswordField(20);
        passwordText.setFont(new Font("Segoe UI", Font.BOLD, 14));
        fieldsPanel.add(passwordText);

        contentPanel.add(fieldsPanel, BorderLayout.CENTER);

        // Actions Panel
        JPanel actionPanel = new JPanel(new FlowLayout());

        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        actionPanel.add(loginButton);

        JButton exitButton = new JButton("Exit");
        exitButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        actionPanel.add(exitButton);

        contentPanel.add(actionPanel, BorderLayout.SOUTH);

        // Actions
        loginButton.addActionListener(e -> login());
        exitButton.addActionListener(e -> System.exit(0));
    }

    private void login() {
        String user = userText.getText().trim().toLowerCase();
        String pass = new String(passwordText.getPassword()).trim().toLowerCase();

        System.out.println("GUI DEBUG: Attempting login with: User='" + user + "', Pass='*****'");

        User loggedInUser = userDAO.validateUser(user, pass);

        if (loggedInUser != null) {
            dispose();
            new DashboardFrame(loggedInUser).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Invalid Username or Password", "Login Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
