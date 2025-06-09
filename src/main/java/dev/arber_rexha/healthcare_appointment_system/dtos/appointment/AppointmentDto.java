package dev.arber_rexha.healthcare_appointment_system.dtos.appointment;

import dev.arber_rexha.healthcare_appointment_system.dtos.clinic.ClinicDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.doctor.DoctorDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.user.UserDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentDto {
    private Integer id;
    private UserDto patient;
    private DoctorDto doctor;
    private ClinicDto clinic;
    private Instant appointmentDate;
    private String status;
    private String notes;
    private boolean hasReview;

}
