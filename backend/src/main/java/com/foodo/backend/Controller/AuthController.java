package com.foodo.backend.Controller;

import com.foodo.backend.Service.AuthService;
import com.foodo.backend.dtos.LoginRequest;
import com.foodo.backend.dtos.RegisterRequest;
import com.foodo.backend.dtos.TokenPair;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * Handles user registration.
     * It now validates the request body and handles exceptions gracefully.
     * @param request The registration request details.
     * @return A response entity containing the token pair or an error message.
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        try {
            TokenPair tokens = authService.registerUser(request);
            // Return 201 CREATED for successful resource creation.
            return ResponseEntity.status(HttpStatus.CREATED).body(tokens);
        } catch (IllegalArgumentException e) {
            // Return 400 BAD REQUEST if email/number is already in use.
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Handles user login.
     * It now validates the request and handles authentication failures correctly.
     * @param request The login request details.
     * @return A response entity containing the token pair or an error message.
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        try {
            TokenPair tokens = authService.login(request);
            return ResponseEntity.ok(tokens);
        } catch (IllegalArgumentException | AuthenticationException e) {
            // Return 401 UNAUTHORIZED for any authentication failure (user not found, bad password).
            // This is more secure as it doesn't reveal whether the user exists.
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid email/number or password."));
        }
    }
}
