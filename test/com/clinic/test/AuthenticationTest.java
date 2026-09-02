package com.clinic.test;

import com.clinic.model.User;
import com.clinic.repository.UserRepository;
import com.clinic.service.AuthenticationService;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class AuthenticationTest {

    private AuthenticationService authService;
    private UserRepository userRepository;

    @Before
    public void setUp() {
        authService = new AuthenticationService();
        userRepository = new UserRepository();
    }

    @Test
    public void testValidLogin() {
        System.out.println("Test 1: Valid Login");

        User user = authService.login("admin", "admin123");

        assertNotNull("User should not be null for valid credentials", user);
        assertEquals("admin", user.getUsername());
        assertEquals("Dr. Admin", user.getFullName());
        assertEquals("manager", user.getRole());

        System.out.println("Valid login passed for: " + user.getUsername());
    }

    @Test
    public void testInvalidPassword() {
        System.out.println("Test 2: Invalid Password");

        User user = authService.login("admin", "wrongpassword");

        assertNull("User should be null for invalid password", user);

        System.out.println("Invalid password test passed");
    }

    @Test
    public void testNonExistentUser() {
        System.out.println("Test 3: Non-existent Username");

        User user = authService.login("nonexistent", "password");

        assertNull("User should be null for non-existent username", user);

        System.out.println("Non-existent username test passed");
    }

    @Test
    public void testEmptyUsername() {
        System.out.println("Test 4: Empty Username");

        User user = authService.login("", "password");

        assertNull("User should be null for empty username", user);

        System.out.println("Empty username test passed");
    }

    @Test
    public void testEmptyPassword() {
        System.out.println("Test 5: Empty Password");

        User user = authService.login("admin", "");

        assertNull("User should be null for empty password", user);

        System.out.println("Empty password test passed");
    }

    @Test
    public void testNullUsername() {
        System.out.println("Test 6: Null Username");

        User user = authService.login(null, "password");

        assertNull("User should be null for null username", user);

        System.out.println("Null username test passed");
    }

    @Test
    public void testUserRoleAuthorization() {
        System.out.println("Test 7: User Role Authorization");

        User admin = authService.login("admin", "admin123");

        assertNotNull("Admin login should work", admin);

        boolean isManager =
                authService.isAuthorized(admin, "manager");

        assertTrue("Admin should have manager role", isManager);

        boolean isReceptionist =
                authService.isAuthorized(admin, "receptionist");

        assertFalse(
                "Admin should NOT have receptionist role",
                isReceptionist
        );

        System.out.println("Role authorization test passed");
    }
}