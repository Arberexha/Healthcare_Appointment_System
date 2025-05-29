package dev.arber_rexha.healthcare_appointment_system.dtos.doctor;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class DoctorCreateDto {
    @NotBlank
    @Size(max = 100)
    private String fullName;

    @NotBlank
    @Email
    @Size(max = 100)
    private String email;

    @NotBlank
    @Size(min = 6, max = 100)
    private String password; // added

    @Size(max = 20)
    private String phoneNumber;

    @NotNull
    private Integer specialtyId;

    @NotNull
    private Integer clinicId;
}
