
package com.designerr.api.user;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(
            @Valid @RequestBody RegisterUserRequest request) {

        UserRole role;

        try {
            role = UserRole.valueOf(request.role().trim().toUpperCase());
        } catch (IllegalArgumentException | NullPointerException exception) {
            return ResponseEntity.badRequest().body("Invalid role");
        }

        try {
            userService.registerUser(
                    request.email(),
                    request.password(),
                    role
            );
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(exception.getMessage());
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("User registered successfully");
    }
}
