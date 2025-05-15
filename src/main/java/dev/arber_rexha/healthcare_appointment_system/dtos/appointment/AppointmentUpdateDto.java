package dev.arber_rexha.healthcare_appointment_system.dtos.appointment;

import lombok.Data;

import java.time.Instant;

@Data
public class AppointmentUpdateDto {
    private Instant appointmentDate;
    private String status;
    private String notes;
}
