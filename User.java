
package com.main;

import java.util.ArrayList;

public class User {

    private String username;
    private String password;
    private String email;

    private boolean loggedIn = false;

    private static ArrayList<User> users = new ArrayList<>();

    // Constructor
    public User(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    // Getters and Setters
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Registration
    public String register() {

        if (username == null || username.isEmpty() ||
            password == null || password.isEmpty() ||
            email == null || email.isEmpty()) {
            return "Please fill all details";
        }

        for (User u : users) {
            if (u.getUsername().equals(username)) {
                return "Username already exists";
            }
        }

        users.add(this);
        return "Registration Successful";
    }

    // Login
    public String login(String username, String password) {

        for (User u : users) {
            if (u.getUsername().equals(username) &&
                u.getPassword().equals(password)) {

                this.loggedIn = true;
                return "Login Successful";
            }
        }

        return "Invalid Username or Password";
    }

    // Logout
    public String logout() {

        if (loggedIn) {
            loggedIn = false;
            return "Logout Successful";
        }

        return "User is not logged in";
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }
}
