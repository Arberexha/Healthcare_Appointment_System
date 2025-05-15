package dev.arber_rexha.healthcare_appointment_system.dtos.clinic;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ClinicCreateDto {
    @NotBlank
    @Size(max = 100)
    private String name;

    private String address;

    @Size(max = 20)
    private String phoneNumber;
}
