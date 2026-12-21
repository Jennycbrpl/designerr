//intermediario entre controlador y el repo

package com.designerr.api.user;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordService passwordService;

    public UserService(
            UserRepository userRepository,
            PasswordService passwordService) {

        this.userRepository = userRepository;
        this.passwordService = passwordService;
    }

    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    public User registerUser(String email, String rawPassword, UserRole role) {

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }

        if (rawPassword == null || rawPassword.isBlank()) {
            throw new IllegalArgumentException("Password is required");
        }

        if (role != UserRole.CLIENT && role != UserRole.DESIGNER) {
            throw new IllegalArgumentException("Invalid role");
        }

        String normalizedEmail = email.trim().toLowerCase();

        if (emailExists(normalizedEmail)) {
            throw new IllegalArgumentException("Email already registered");
        }

        String passwordHash = passwordService.hashPassword(rawPassword);

        User user = new User(normalizedEmail, passwordHash, role);

        return userRepository.save(user);
    }
}
