package dev.arber_rexha.healthcare_appointment_system.entities;


import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum Permission {
    APPOINTMENT_READ("appointment:read"),
    APPOINTMENT_WRITE("appointment:write"),
    DOCTOR_READ("doctor:read"),
    DOCTOR_WRITE("doctor:write"),
    PATIENT_READ("patient:read"),
    PATIENT_WRITE("patient:write");

    @Getter
    private final String permission;
}
