package com.reservation;

import java.util.HashMap;

public class UserManager {
    private HashMap<String, String> clients = new HashMap<>();

    // Client signup
    public boolean signUp(String username, String password) {
        if (clients.containsKey(username)) {
            System.out.println("Client username already exists.");
            return false;
        }
        clients.put(username, password);
        System.out.println("Client account created successfully!");
        return true;
    }

    // Client login
    public boolean login(String username, String password) {
        if (!clients.containsKey(username)) {
            System.out.println("Client account not found. Please sign up first.");
            return false;
        }
        if (clients.get(username).equals(password)) {
            return true;
        } else {
            System.out.println("Incorrect password. Try again.");
            return false;
        }
    }
}
