package com.example.scheduler.service;

import com.example.scheduler.model.User;
import com.example.scheduler.persistence.Storage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * AuthService manages simple user store (map username -> User) persisted in "users.dat".
 * Passwords are plain text here (for demo). In production always hash + salt.
 */
public class AuthService {
    private static final String USERS_FILE = "users.dat";
    private final Map<String, User> users = new HashMap<>();

    public AuthService() {
        loadUsers();
    }

    private void loadUsers() {
        try {
            Map<String, User> loaded = Storage.loadObject(USERS_FILE, Map.class);
            if (loaded != null) users.putAll(loaded);
        } catch (Exception e) {
            // ignore startup errors
        }
    }

    private void persistUsers() {
        try {
            Storage.saveObject(USERS_FILE, (HashMap<String, User>) users);
        } catch (IOException e) {
            System.err.println("Failed to persist users: " + e.getMessage());
        }
    }

    public synchronized void register(String username, String password, String email) {
        if (username == null || username.isBlank()) throw new IllegalArgumentException("Username required");
        if (password == null || password.isBlank()) throw new IllegalArgumentException("Password required");
        if (users.containsKey(username)) throw new IllegalArgumentException("Username already exists");
        User u = new User(username, password, email);
        users.put(username, u);
        persistUsers();
    }

    public Optional<User> login(String username, String password) {
        User u = users.get(username);
        if (u == null) return Optional.empty();
        if (!u.verifyPassword(password)) return Optional.empty();
        return Optional.of(u);
    }
}
