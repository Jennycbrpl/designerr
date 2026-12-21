package com.designerr.api.user;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordServiceTest {

    private final PasswordService passwordService = new PasswordService();

    @Test
    void shouldHashPassword() {
        String password = "Designerr123";

        String hash = passwordService.hashPassword(password);

        assertNotEquals(password, hash);
        assertTrue(passwordService.verifyPassword(password, hash));
    }

    @Test
    void shouldRejectIncorrectPassword() {
        String password = "Designerr123";

        String hash = passwordService.hashPassword(password);

        assertFalse(passwordService.verifyPassword("WrongPassword", hash));
    }
}