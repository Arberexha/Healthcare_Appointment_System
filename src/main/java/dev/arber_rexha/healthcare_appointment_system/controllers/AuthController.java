package dev.arber_rexha.healthcare_appointment_system.controllers;


import dev.arber_rexha.healthcare_appointment_system.dtos.auth.AuthResponse;
import dev.arber_rexha.healthcare_appointment_system.dtos.auth.LoginRequest;
import dev.arber_rexha.healthcare_appointment_system.dtos.user.UserRequestRegistrationDto;
import dev.arber_rexha.healthcare_appointment_system.services.AuthenticationService;
import dev.arber_rexha.healthcare_appointment_system.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationService service;
    private final UserService userService;


    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        // hapi 1: authenticate userin
        var user = service.authenticate(request.getEmail(), request.getPassword());

        var token = service.generateToken(user);

        var authResponse = new AuthResponse(token, 86400L); // 24 hours
        return  ResponseEntity.ok(authResponse);
    }


    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody UserRequestRegistrationDto request) {
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            return ResponseEntity.badRequest().build(); // ose mund të kthesh error të personalizuar
        }

        // Hapi 2: regjistro përdoruesin
        var savedUser = userService.register(request);

        // Hapi 3: gjenero token për përdoruesin e ri
        var token = service .generateToken(savedUser);

        return ResponseEntity.ok(new AuthResponse(token, 86400L));
    }
}
