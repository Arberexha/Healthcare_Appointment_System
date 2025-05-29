package dev.arber_rexha.healthcare_appointment_system.dtos.doctor;

import dev.arber_rexha.healthcare_appointment_system.dtos.clinic.ClinicDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.speciality.SpecialtyDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorDto {
    private Integer id;
    private String fullName;     // From User
    private String email;        // From User
    private String phoneNumber;  // Doctor-specific or from User, your choice
    private Boolean available;
    private SpecialtyDto specialty;
    private ClinicDto clinic;
}
