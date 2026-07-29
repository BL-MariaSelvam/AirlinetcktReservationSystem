package com.airline.reservation.user;

import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class UserServiceTest {
    @Test
    void registerAndAuthenticateUser() {
        UserService service = new UserService();
        User user = service.registerUser("U1", "Maria", "maria@example.com", "9876543210", "secret123");

        assertEquals("U1", user.getUserId());
        assertTrue(service.authenticate("maria@example.com", "secret123").isPresent());
        assertTrue(service.authenticate("maria@example.com", "wrong").isEmpty());
    }

    @Test
    void resetPasswordUpdatesStoredPassword() {
        UserService service = new UserService();
        service.registerUser("U2", "John", "john@example.com", "9123456789", "oldpass");
        service.resetPassword("john@example.com", "newpass");

        Optional<User> authenticated = service.authenticate("john@example.com", "newpass");
        assertTrue(authenticated.isPresent());
    }
}
