package dev.arber_rexha.healthcare_appointment_system.entities;


import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collections;
import java.util.List;
import java.util.Set;

import static dev.arber_rexha.healthcare_appointment_system.entities.Permission.*;

@RequiredArgsConstructor
public enum Role {
    ADMIN(Set.of(APPOINTMENT_READ, APPOINTMENT_WRITE, DOCTOR_READ, DOCTOR_WRITE, PATIENT_READ, PATIENT_WRITE)),
    DOCTOR(Set.of(APPOINTMENT_READ, APPOINTMENT_WRITE, PATIENT_READ)),
    PATIENT(Set.of(APPOINTMENT_READ)),
    RECEPTIONIST(Set.of(APPOINTMENT_READ, APPOINTMENT_WRITE, PATIENT_READ, PATIENT_WRITE));

    @Getter
    private final Set<Permission> permissions;

    public List<SimpleGrantedAuthority> getAuthorities() {
        var authorities = new java.util.ArrayList<>(permissions.stream()
                .map(permission -> new SimpleGrantedAuthority(permission.getPermission()))
                .toList());

        authorities.add(new SimpleGrantedAuthority("ROLE_" + this.name()));
        return authorities;
    }
}
