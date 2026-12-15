package service;

import java.util.HashMap;
import java.util.Map;

public class RegistrationService {
    // Stores username -> password in memory
    public static Map<String, String> registeredUsers = new HashMap<>();

    static {
        // Default pre-registered user
        registeredUsers.put("admin", "admin123");
    }

    public boolean registerUser(String username, String password) {
        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            return false;
        }
        if (registeredUsers.containsKey(username)) {
            return false; // User already exists
        }
        registeredUsers.put(username, password);
        return true;
    }
}