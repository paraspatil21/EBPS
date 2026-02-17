package com.ebps.model;

import java.sql.Timestamp;

public class Payment {
    private String paymentId;
    private int billId;
    private Timestamp paymentDate;
    private double amount;
    private String bank;
    private String status;
    private double units;
    private String customerName;

    public Payment() {
    }

    public Payment(String paymentId, int billId, double amount, String bank) {
        this.paymentId = paymentId;
        this.billId = billId;
        this.amount = amount;
        this.bank = bank;
        this.paymentDate = new Timestamp(System.currentTimeMillis());
        this.status = "success";
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public int getBillId() {
        return billId;
    }

    public void setBillId(int billId) {
        this.billId = billId;
    }

    public Timestamp getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Timestamp paymentDate) {
        this.paymentDate = paymentDate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getUnits() {
        return units;
    }

    public void setUnits(double units) {
        this.units = units;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
}
