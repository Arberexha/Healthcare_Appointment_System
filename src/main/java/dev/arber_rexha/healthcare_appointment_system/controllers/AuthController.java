// src/main/java/dev/arber_rexha/healthcare_appointment_system/controllers/AuthController.java

package dev.arber_rexha.healthcare_appointment_system.controllers;

import dev.arber_rexha.healthcare_appointment_system.dtos.auth.AuthResponse;
import dev.arber_rexha.healthcare_appointment_system.dtos.auth.LoginRequest;
import dev.arber_rexha.healthcare_appointment_system.dtos.auth.ResetPasswordRequest;
import dev.arber_rexha.healthcare_appointment_system.dtos.user.UserRequestRegistrationDto;
import dev.arber_rexha.healthcare_appointment_system.entities.User;
import dev.arber_rexha.healthcare_appointment_system.repositories.UserRepository;
import dev.arber_rexha.healthcare_appointment_system.services.AuthenticationService;
import dev.arber_rexha.healthcare_appointment_system.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationService service;
    private final UserService userService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        var user = service.authenticate(request.getEmail(), request.getPassword());
        var token = service.generateToken(user);
        var authResponse = new AuthResponse(token, 86400L); // 24 hours
        return ResponseEntity.ok(authResponse);
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody UserRequestRegistrationDto request) {
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            return ResponseEntity.badRequest().body(null);
        }

        var savedUser = userService.register(request);
        var token = service.generateToken(savedUser);
        return ResponseEntity.ok(new AuthResponse(token, 86400L));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody ResetPasswordRequest request) {
        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());

        if (userOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "User not found"));
        }

        User user = userOptional.get();
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        return ResponseEntity.ok(Map.of("message", "Password reset successfully"));
    }
}
