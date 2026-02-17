package com.ebps.ui;

import com.ebps.model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class DashboardFrame extends JFrame {
    private User currentUser;

    public DashboardFrame(User user) {
        this.currentUser = user;
        setTitle("Dashboard - Electricity Bill Payment System");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full Screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        add(mainPanel);

        // --- Left Sidebar ---
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(250, getHeight()));
        sidebar.setBorder(new EmptyBorder(20, 10, 20, 10));

        // Sidebar Title
        JLabel lblTitle = new JLabel("EBPS Customer");
        lblTitle.setForeground(Color.BLACK); // Explicitly Black
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24)); // Bold
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(lblTitle);

        sidebar.add(Box.createVerticalStrut(20)); // Spacer

        JLabel lblUser = new JLabel("User: " + currentUser.getUsername().toLowerCase());
        lblUser.setForeground(Color.BLACK);
        lblUser.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblUser.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(lblUser);

        sidebar.add(Box.createVerticalStrut(40)); // Spacer

        // Navigation Buttons

        // Navigation Buttons
        final ViewBillsFrame[] openViewBills = { null };

        JButton btnViewBills = createSidebarButton("View Own Bills");
        btnViewBills.addActionListener(e -> {
            if (openViewBills[0] == null || !openViewBills[0].isDisplayable()) {
                openViewBills[0] = new ViewBillsFrame(currentUser);
                openViewBills[0].setVisible(true);
            } else {
                openViewBills[0].toFront();
            }
        });
        sidebar.add(btnViewBills);
        sidebar.add(Box.createVerticalStrut(10));

        JButton btnGenerateBill = createSidebarButton("Generate Bill");
        btnGenerateBill.addActionListener(e -> {
            new GenerateBillFrame(currentUser, () -> {
                if (openViewBills[0] != null && openViewBills[0].isDisplayable()) {
                    // Logic to refresh ViewBillsFrame table
                    // We need a refresh method in ViewBillsFrame
                    openViewBills[0].refreshData();
                }
            }).setVisible(true);
        });
        sidebar.add(btnGenerateBill);
        sidebar.add(Box.createVerticalStrut(10));

        JButton btnPaymentHistory = createSidebarButton("View Payment History");
        btnPaymentHistory.addActionListener(e -> new PaymentHistoryFrame(currentUser).setVisible(true));
        sidebar.add(btnPaymentHistory);

        // Push Logout to bottom
        sidebar.add(Box.createVerticalGlue());

        JButton btnLogout = createSidebarButton("Logout");
        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new LoginFrame().setVisible(true);
            }
        });
        sidebar.add(btnLogout);

        mainPanel.add(sidebar, BorderLayout.WEST);

        // --- Center Content Area ---
        JPanel contentPanel = new JPanel(new GridBagLayout());

        String welcomeMsg = "<html><center>Welcome to Electricity Bill Payment System<br>" +
                "Logged in as: " + currentUser.getUsername().toLowerCase() + "<br><br>" +
                "<p style='font-size:12px;'>Select an option from the left menu to begin.</p></center></html>";

        JLabel lblWelcome = new JLabel(welcomeMsg);
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 24));
        contentPanel.add(lblWelcome);

        mainPanel.add(contentPanel, BorderLayout.CENTER);
    }

    private JButton createSidebarButton(String text) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
