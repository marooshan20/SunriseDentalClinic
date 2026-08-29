package com.clinic.service;

import com.clinic.model.User;
import com.clinic.repository.UserRepository;

public class AuthenticationService {
    
    private UserRepository userRepository;
    
   
    public AuthenticationService() {
        this.userRepository = new UserRepository();
    }
   
    public User login(String username, String password) {
        
        if (username == null || username.trim().isEmpty()) {
            System.err.println("Username cannot be empty");
            return null;
        }
        
        if (password == null || password.trim().isEmpty()) {
            System.err.println("Password cannot be empty");
            return null;
        }
        
        
        User user = userRepository.authenticate(username, password);
        
        if (user != null) {
            System.out.println("Login successful: " + user.getFullName() + " (" + user.getRole() + ")");
        } else {
            System.err.println("Login failed: Invalid username or password");
        }
        
        return user;
    }
    
   
    public boolean isAuthorized(User user, String requiredRole) {
        if (user == null) {
            return false;
        }
        return user.getRole().equalsIgnoreCase(requiredRole);
    }
    
   
    public void logout(User user) {
        if (user != null) {
            System.out.println("Logout successful: " + user.getFullName());
        } else {
            System.out.println("Logout successful");
        }
    }
}