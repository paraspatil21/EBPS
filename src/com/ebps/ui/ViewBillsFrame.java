package com.ebps.ui;

import com.ebps.model.Bill;
import com.ebps.model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ViewBillsFrame extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private List<Bill> bills;
    private JComboBox<String> statusFilter;
    private User currentUser;
    private javax.swing.table.TableRowSorter<DefaultTableModel> sorter;

    public ViewBillsFrame(User user) {
        this.currentUser = user;
        setTitle("View Bills");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full Screen
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initUI();
        loadBills("all");
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        add(mainPanel);

        // Filter Panel
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JLabel lblFilter = new JLabel("Filter by Status:");
        lblFilter.setFont(new Font("Segoe UI", Font.BOLD, 14));
        filterPanel.add(lblFilter);

        String[] statuses = { "All", "Paid", "Unpaid" };
        statusFilter = new JComboBox<>(statuses);
        statusFilter.setFont(new Font("Segoe UI", Font.BOLD, 14));
        filterPanel.add(statusFilter);

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.setFont(new Font("Segoe UI", Font.BOLD, 14));
        filterPanel.add(btnRefresh);

        mainPanel.add(filterPanel, BorderLayout.NORTH);

        // Table
        String[] columns = { "Bill ID", "Customer", "Units", "Amount", "Status", "Date", "Action" };
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setRowHeight(30);

        // Sorting & Filtering
        sorter = new javax.swing.table.TableRowSorter<>(model);
        table.setRowSorter(sorter);

        // Action Listener for "Pay Now" column click
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int column = table.getColumnModel().getColumnIndexAtX(e.getX());
                int row = e.getY() / table.getRowHeight();

                if (row < table.getRowCount() && row >= 0 && column == 6) {
                    payBillAtRow(row);
                }
            }
        });

        mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);

        // Bottom Actions
        JPanel buttonPanel = new JPanel();

        JButton btnPay = new JButton("Pay Now");
        btnPay.setFont(new Font("Segoe UI", Font.BOLD, 14));
        buttonPanel.add(btnPay);

        JButton btnDelete = new JButton("Delete Unpaid");
        btnDelete.setFont(new Font("Segoe UI", Font.BOLD, 14));
        buttonPanel.add(btnDelete);

        JButton btnBack = new JButton("Back");
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 14));
        buttonPanel.add(btnBack);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Actions
        btnPay.addActionListener(e -> paySelectedBill());
        btnDelete.addActionListener(e -> deleteSelectedBill());
        statusFilter.addActionListener(e -> applyFilter());
        btnRefresh.addActionListener(e -> loadBills("all"));
        btnBack.addActionListener(e -> dispose());
    }

    private void applyFilter() {
        String filter = (String) statusFilter.getSelectedItem();
        if ("all".equalsIgnoreCase(filter)) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)^" + filter + "$", 4)); // Case-insensitive exact match on
                                                                                   // col 4
        }
    }

    public void refreshData() {
        loadBills((String) statusFilter.getSelectedItem());
    }

    private void loadBills(String statusFilterSelected) {
        model.setRowCount(0);
        com.ebps.dao.BillDAO billDAO = new com.ebps.dao.BillDAO();
        bills = billDAO.getBillsByCustomerId(currentUser.getCustomerId());

        for (Bill b : bills) {
            String status = b.getStatus();
            String actionText = "paid".equalsIgnoreCase(status) ? "Paid" : "Pay Now";

            model.addRow(new Object[] {
                    b.getBillId(),
                    b.getCustomerName(),
                    String.format("%.2f", b.getUnits()),
                    String.format("%.2f", b.getAmount()),
                    status,
                    b.getBillDate().toString(),
                    actionText
            });
        }
        applyFilter();
    }

    private void paySelectedBill() {
        int viewRow = table.getSelectedRow();
        if (viewRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a Bill to Pay");
            return;
        }
        int modelRow = table.convertRowIndexToModel(viewRow);
        payBillAtRow(modelRow);
    }

    private void payBillAtRow(int modelRow) {
        String status = (String) model.getValueAt(modelRow, 4);
        if ("paid".equalsIgnoreCase(status)) {
            JOptionPane.showMessageDialog(this, "Bill is Already Paid!");
            return;
        }

        if (modelRow < bills.size()) {
            Bill selectedBill = bills.get(modelRow);
            new PaymentDialog(this, selectedBill).setVisible(true);
        }
    }

    private void deleteSelectedBill() {
        int viewRow = table.getSelectedRow();
        if (viewRow == -1) {
            JOptionPane.showMessageDialog(this, "Select an Unpaid Bill to Delete");
            return;
        }
        int modelRow = table.convertRowIndexToModel(viewRow);

        String status = (String) model.getValueAt(modelRow, 4);
        if ("paid".equalsIgnoreCase(status)) {
            JOptionPane.showMessageDialog(this, "Cannot Delete a Paid Bill!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this unpaid bill?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            model.removeRow(modelRow);
            bills.remove(modelRow);
            JOptionPane.showMessageDialog(this, "Bill Deleted Successfully!");
        }
    }
}
