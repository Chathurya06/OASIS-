package com.reservation;

import java.util.HashMap;

public class CompanyManager {
    private HashMap<String, String> companyUsers = new HashMap<>();

    // Signup for company staff
    public boolean signUp(String username, String password) {
        if (companyUsers.containsKey(username)) {
            System.out.println("Company username already exists.");
            return false;
        }
        companyUsers.put(username, password);
        System.out.println("Company account created successfully!");
        return true;
    }

    // Login validation
    public boolean login(String username, String password) {
        if (!companyUsers.containsKey(username)) {
            System.out.println("Company account not found. Please sign up first.");
            return false;
        }
        if (companyUsers.get(username).equals(password)) {
            return true;
        } else {
            System.out.println("Incorrect password. Try again.");
            return false;
        }
    }
}
