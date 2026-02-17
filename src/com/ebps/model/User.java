package com.ebps.model;

public class User {
    private String username;
    private String password;
    private int customerId;

    public User() {
    }

    public User(String username, String password, int customerId) {
        this.username = username;
        this.password = password;
        this.customerId = customerId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
}
