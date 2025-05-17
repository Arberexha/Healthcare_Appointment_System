package dev.arber_rexha.healthcare_appointment_system.mappers;

import dev.arber_rexha.healthcare_appointment_system.dtos.speciality.SpecialtyDto;
import dev.arber_rexha.healthcare_appointment_system.entities.Specialty;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SpecialityMapper {
    SpecialtyDto toDto(Specialty specialty);
}
