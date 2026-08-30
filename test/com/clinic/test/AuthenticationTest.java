package com.clinic.test;

import com.clinic.model.User;
import com.clinic.repository.UserRepository;
import com.clinic.service.AuthenticationService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit Test Class for Authentication System
 * Tests login functionality with valid and invalid credentials
 */
public class AuthenticationTest {

    private AuthenticationService authService;
    private UserRepository userRepository;

    @BeforeEach
    public void setUp() {
        authService = new AuthenticationService();
        userRepository = new UserRepository();
    }

    /**
     * Test 1: Login with valid credentials
     * Expected: User object should not be null
     */
    @Test
    public void testValidLogin() {
        System.out.println("Test 1: Valid Login");
        
        User user = authService.login("admin", "admin123");
        
        assertNotNull(user, "User should not be null for valid credentials");
        assertEquals("admin", user.getUsername(), "Username should match");
        assertEquals("Dr. Admin", user.getFullName(), "Full name should match");
        assertEquals("manager", user.getRole(), "Role should be manager");
        
        System.out.println("  ✅ Valid login passed for: " + user.getUsername());
    }

    /**
     * Test 2: Login with invalid password
     * Expected: User object should be null
     */
    @Test
    public void testInvalidPassword() {
        System.out.println("Test 2: Invalid Password");
        
        User user = authService.login("admin", "wrongpassword");
        
        assertNull(user, "User should be null for invalid password");
        
        System.out.println("  ✅ Invalid password test passed");
    }

    /**
     * Test 3: Login with non-existent username
     * Expected: User object should be null
     */
    @Test
    public void testNonExistentUser() {
        System.out.println("Test 3: Non-existent Username");
        
        User user = authService.login("nonexistent", "password");
        
        assertNull(user, "User should be null for non-existent username");
        
        System.out.println("  ✅ Non-existent username test passed");
    }

    /**
     * Test 4: Login with empty username
     * Expected: User object should be null
     */
    @Test
    public void testEmptyUsername() {
        System.out.println("Test 4: Empty Username");
        
        User user = authService.login("", "password");
        
        assertNull(user, "User should be null for empty username");
        
        System.out.println("  ✅ Empty username test passed");
    }

    /**
     * Test 5: Login with empty password
     * Expected: User object should be null
     */
    @Test
    public void testEmptyPassword() {
        System.out.println("Test 5: Empty Password");
        
        User user = authService.login("admin", "");
        
        assertNull(user, "User should be null for empty password");
        
        System.out.println("  ✅ Empty password test passed");
    }

    /**
     * Test 6: Login with null username
     * Expected: User object should be null
     */
    @Test
    public void testNullUsername() {
        System.out.println("Test 6: Null Username");
        
        User user = authService.login(null, "password");
        
        assertNull(user, "User should be null for null username");
        
        System.out.println("  ✅ Null username test passed");
    }

    /**
     * Test 7: User role validation for authorized access
     */
    @Test
    public void testUserRoleAuthorization() {
        System.out.println("Test 7: User Role Authorization");
        
        User admin = authService.login("admin", "admin123");
        assertNotNull(admin, "Admin login should work");
        
        boolean isManager = authService.isAuthorized(admin, "manager");
        assertTrue(isManager, "Admin should have manager role");
        
        boolean isReceptionist = authService.isAuthorized(admin, "receptionist");
        assertFalse(isReceptionist, "Admin should NOT have receptionist role");
        
        System.out.println("  ✅ Role authorization test passed");
    }
}