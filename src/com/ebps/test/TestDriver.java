package com.ebps.test;

public class TestDriver {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("SUCCESS: MySQL JDBC Driver found and loaded.");
        } catch (ClassNotFoundException e) {
            System.out.println("FAILURE: MySQL JDBC Driver NOT found.");
            e.printStackTrace();
        }
    }
}
