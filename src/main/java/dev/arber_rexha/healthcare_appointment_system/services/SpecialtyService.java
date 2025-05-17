package dev.arber_rexha.healthcare_appointment_system.services;

import dev.arber_rexha.healthcare_appointment_system.dtos.speciality.CreateSpecialtyDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.speciality.SpecialtyDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.speciality.UpdateSpecialtyDto;
import dev.arber_rexha.healthcare_appointment_system.entities.Specialty;

import java.util.List;

public interface SpecialtyService {
    SpecialtyDto findbyId(Integer id);
    SpecialtyDto createSpeciality(CreateSpecialtyDto dto);
    SpecialtyDto updateSpeciality(Integer id, UpdateSpecialtyDto dto);
    void deleteSpeciality(Integer id);

    List<Specialty> listAllSpecialities();
}
