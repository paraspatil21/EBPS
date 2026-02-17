package com.ebps.model;

import java.sql.Date;

public class Bill {
    private int billId;
    private int customerId;
    private double units;
    private double amount;
    private Date billDate;
    private String status;
    private String customerName; // transient for display

    public Bill() {
    }

    public Bill(int customerId, double units) {
        this.customerId = customerId;
        this.units = units;
        this.amount = calculateBill(units);
        this.billDate = new Date(System.currentTimeMillis());
        this.status = "unpaid";
    }

    /*
     * Slab Rates:
     * 0–100 units → ₹3 per unit
     * 101–200 units → ₹4.5 per unit
     * 201–300 units → ₹6 per unit
     * Above 300 units → ₹7.5 per unit
     */
    public static double calculateBill(double units) {
        if (units <= 100) {
            return units * 3;
        } else if (units <= 200) {
            return (100 * 3) + (units - 100) * 4.5;
        } else if (units <= 300) {
            return (100 * 3) + (100 * 4.5) + (units - 200) * 6;
        } else {
            return (100 * 3) + (100 * 4.5) + (100 * 6) + (units - 300) * 7.5;
        }
    }

    public int getBillId() {
        return billId;
    }

    public void setBillId(int billId) {
        this.billId = billId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public double getUnits() {
        return units;
    }

    public void setUnits(double units) {
        this.units = units;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Date getBillDate() {
        return billDate;
    }

    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
}
