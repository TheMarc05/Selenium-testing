package com.summerpractice.models;

public class Credentials {
    private String id;
    private String username;
    private String password;

    public Credentials() {
    }
    // Getters
    public String getId() {
        return id;
    }
    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }
    // Optional: setters if needed
    public void setId(String id) {
        this.id = id;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public void setPassword(String password) {
        this.password = password;
    }
}