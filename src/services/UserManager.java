// services/UserManager.java
package services;

import models.User;
import exceptions.AuthenticationException;
import java.util.HashMap;
import java.util.Map;

public class UserManager {
    private Map<String, User> users;
    private User currentUser;

    public UserManager() {
        users = new HashMap<>();
        currentUser = null;
        // Add some default users
        users.put("admin", new User("admin", "admin123"));
        users.put("user1", new User("user1", "password1"));
    }

    public void register(String username, String password) throws AuthenticationException {
        if (users.containsKey(username)) {
            throw new AuthenticationException("Username already exists!");
        }
        if (username.length() < 3) {
            throw new AuthenticationException("Username must be at least 3 characters!");
        }
        if (password.length() < 4) {
            throw new AuthenticationException("Password must be at least 4 characters!");
        }
        
        users.put(username, new User(username, password));
        System.out.println("User registered successfully!");
    }

    public void login(String username, String password) throws AuthenticationException {
        User user = users.get(username);
        if (user == null) {
            throw new AuthenticationException("User not found!");
        }
        if (!user.authenticate(password)) {
            throw new AuthenticationException("Incorrect password!");
        }
        
        if (currentUser != null) {
            currentUser.logout();
        }
        
        user.login();
        currentUser = user;
        System.out.println("Login successful! Welcome, " + username + "!");
    }

    public void logout() {
        if (currentUser != null) {
            currentUser.logout();
            System.out.println("Logged out successfully!");
            currentUser = null;
        }
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean isUserLoggedIn() {
        return currentUser != null && currentUser.isLoggedIn();
    }
}