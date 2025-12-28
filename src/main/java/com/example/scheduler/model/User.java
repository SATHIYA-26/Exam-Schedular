package com.example.scheduler.model;

import java.io.Serializable;
import java.util.Objects;

/** User model */
public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String username;
    private String password; // in real app hash this
    private String email;

    public User(String username, String password, String email) {
        if (username == null || username.isBlank()) throw new IllegalArgumentException("Username required");
        if (password == null || password.isBlank()) throw new IllegalArgumentException("Password required");
        this.username = username.trim();
        this.password = password;
        this.email = email == null ? "" : email.trim();
    }

    public String getUsername() { return username; }
    public boolean verifyPassword(String pw) { return Objects.equals(password, pw); }
    public void setPassword(String newPw) {
        if (newPw == null || newPw.isBlank()) throw new IllegalArgumentException("Password required");
        this.password = newPw;
    }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email == null ? "" : email.trim(); }
}
