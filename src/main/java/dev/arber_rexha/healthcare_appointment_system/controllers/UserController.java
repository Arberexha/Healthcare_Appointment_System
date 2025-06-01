package dev.arber_rexha.healthcare_appointment_system.controllers;

import dev.arber_rexha.healthcare_appointment_system.dtos.user.UserCreateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.user.UserDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.user.UserUpdateDto;
import dev.arber_rexha.healthcare_appointment_system.entities.User;
import dev.arber_rexha.healthcare_appointment_system.security.AppUserDetails;
import dev.arber_rexha.healthcare_appointment_system.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Validated
public class UserController {
    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserDto>> listAllUsers() {
        return ResponseEntity.ok(userService.listAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> findUserById(@PathVariable Integer id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PostMapping
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(dto));
    }

    @PostMapping("/receptionists")
    public ResponseEntity<UserDto> createReceptionist(@Valid @RequestBody UserCreateDto dto) {
        dto.setRole("RECEPTIONIST"); // Enforce role to prevent role spoofing
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable Integer id, @Valid @RequestBody UserUpdateDto dto) {
        return ResponseEntity.ok(userService.updateUser(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }



}
