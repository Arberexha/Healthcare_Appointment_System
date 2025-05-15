package dev.arber_rexha.healthcare_appointment_system.dtos.doctor;

import dev.arber_rexha.healthcare_appointment_system.dtos.clinic.ClinicDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.SpecialityDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorDto {
    private Integer id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private Boolean available;
    private SpecialityDto specialty;
    private ClinicDto clinic;
}
