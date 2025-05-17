package dev.arber_rexha.healthcare_appointment_system.dtos.doctor;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class DoctorUpdateDto {
    @Size(max = 100)
    private String fullName;

    @Size(max = 20)
    private String phoneNumber;

    private Boolean available;
}
