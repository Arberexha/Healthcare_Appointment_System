package dev.arber_rexha.healthcare_appointment_system.dtos.appointment;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.Instant;

@Data
public class AppointmentCreateDto {
    @NotNull
    private Integer patientId;

    @NotNull
    private Integer doctorId;

    @NotNull
    private Integer clinicId;

    @NotNull
    @Future
    private Instant appointmentDate;

    private String notes;
}
