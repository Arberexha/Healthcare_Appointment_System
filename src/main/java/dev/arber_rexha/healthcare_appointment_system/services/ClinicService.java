package dev.arber_rexha.healthcare_appointment_system.services;

import dev.arber_rexha.healthcare_appointment_system.dtos.clinic.ClinicCreateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.clinic.ClinicDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.clinic.ClinicUpdateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.doctor.DoctorDto;

import java.util.List;

public interface ClinicService {
    ClinicDto createClinic(ClinicCreateDto dto);
    ClinicDto getClinicById(Integer id);
    ClinicDto updateClinic(Integer id, ClinicUpdateDto dto);
    List<ClinicDto> listAllClinics();
    void deleteClinic(Integer id);
    List<DoctorDto> getDoctorsByClinicId(Integer id);
}
