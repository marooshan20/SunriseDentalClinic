package com.clinic.controller;

import com.clinic.model.User;
import com.clinic.service.AuthenticationService;


public class LoginController {
    
    private AuthenticationService authService;
    
    public LoginController() {
        this.authService = new AuthenticationService();
    }
    
    
    public User processLogin(String username, String password) {
        
        return authService.login(username, password);
    }
    
    
    public void processLogout(User user) {
        authService.logout(user);
    }
}