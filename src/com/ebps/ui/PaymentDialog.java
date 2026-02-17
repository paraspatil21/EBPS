package com.ebps.ui;

import com.ebps.dao.PaymentDAO;
import com.ebps.model.Bill;
import com.ebps.model.Payment;

import javax.swing.*;
import java.awt.*;

public class PaymentDialog extends JDialog {
    private Bill bill;
    private JTextField upiText;
    private JComboBox<String> bankCombo;
    private PaymentDAO paymentDAO;
    private String currentPaymentId;

    public PaymentDialog(Frame owner, Bill bill) {
        super(owner, "Bill Payment", true); // Modal
        this.bill = bill;
        this.paymentDAO = new PaymentDAO();
        this.currentPaymentId = "pay" + System.currentTimeMillis();

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width, screenSize.height);

        initUI();
    }

    private void initUI() {
        JPanel mainContainer = new JPanel(new GridBagLayout());
        add(mainContainer);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        mainContainer.add(panel);

        JLabel lblAmount = new JLabel("Pay Rs. " + bill.getAmount());
        lblAmount.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblAmount.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblAmount);

        panel.add(Box.createVerticalStrut(20));

        JLabel lblQR = new JLabel();
        lblQR.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblQR.setPreferredSize(new Dimension(250, 250));
        lblQR.setMaximumSize(new Dimension(250, 250));
        lblQR.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

        // Load image from portable images folder (Absolute Path Fix)
        String qrPath = "C:\\Users\\admin\\Desktop\\Electricity Bill Payment System\\images\\Electricity_QR_image.jpeg";
        java.io.File file = new java.io.File(qrPath);

        if (file.exists()) {
            try {
                ImageIcon icon = new ImageIcon(qrPath);
                Image img = icon.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
                lblQR.setIcon(new ImageIcon(img));
            } catch (Exception e) {
                lblQR.setText("Error Loading QR Image");
                lblQR.setHorizontalAlignment(SwingConstants.CENTER);
            }
        } else {
            lblQR.setText("QR Image Not Found");
            lblQR.setHorizontalAlignment(SwingConstants.CENTER);
        }
        panel.add(lblQR);

        panel.add(Box.createVerticalStrut(10));

        JLabel lblScan = new JLabel("Scan QR Code to Pay");
        lblScan.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblScan.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblScan);

        panel.add(Box.createVerticalStrut(30));

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setMaximumSize(new Dimension(400, 120));
        panel.add(formPanel);

        formPanel.add(new JLabel("Payment ID:"));
        formPanel.add(new JLabel(currentPaymentId));

        formPanel.add(new JLabel("Bank:"));
        String[] banks = { "SBI", "HDFC", "ICICI", "AXIS" };
        bankCombo = new JComboBox<>(banks);
        formPanel.add(bankCombo);

        formPanel.add(new JLabel("Your UPI ID:"));
        upiText = new JTextField();
        formPanel.add(upiText);

        panel.add(Box.createVerticalStrut(30));

        JButton btnPay = new JButton("Pay Now");
        btnPay.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnPay.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnPay.addActionListener(e -> processPayment());
        panel.add(btnPay);

        JButton btnBack = new JButton("Back");
        btnBack.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnBack.addActionListener(e -> dispose());
        panel.add(Box.createVerticalStrut(10));
        panel.add(btnBack);
    }

    private void processPayment() {
        String bank = (String) bankCombo.getSelectedItem();
        String upi = upiText.getText().trim();

        // 1. Simple UPI Check
        if (upi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter UPI ID");
            return;
        }

        Payment payment = new Payment(currentPaymentId, bill.getBillId(), bill.getAmount(), bank);

        // 2. Process Atomic Transaction (Bill + Payment)
        if (paymentDAO.processPayment(payment, bill)) {

            JOptionPane.showMessageDialog(this, "Payment Successful\nYour UPI ID noted: " + upi);

            // 3. Multi-Frame Refresh (Professional Sync)
            for (Window window : Window.getWindows()) {
                if (window instanceof ViewBillsFrame) {
                    ((ViewBillsFrame) window).refreshData();
                } else if (window instanceof PaymentHistoryFrame) {
                    ((PaymentHistoryFrame) window).refreshData();
                }
            }

            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Payment failed. Try again.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
