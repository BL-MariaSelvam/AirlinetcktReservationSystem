package com.airline.reservation.user;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class UserService {
    private final Map<String, User> usersByEmail = new HashMap<>();

    public User registerUser(String userId, String name, String email, String phone, String password) {
        User user = new User(userId, name, email, phone, password);
        usersByEmail.put(email.toLowerCase(), user);
        return user;
    }

    public Optional<User> authenticate(String email, String password) {
        User user = usersByEmail.get(email.toLowerCase());
        if (user == null) {
            return Optional.empty();
        }
        if (user.getPassword().equals(password) && user.isActive()) {
            return Optional.of(user);
        }
        return Optional.empty();
    }

    public void resetPassword(String email, String newPassword) {
        User user = usersByEmail.get(email.toLowerCase());
        if (user != null) {
            // In a full system, this would be stored securely; kept simple for the demo.
            usersByEmail.put(email.toLowerCase(), new User(user.getUserId(), user.getName(), user.getEmail(), user.getPhone(), newPassword));
        }
    }
}
