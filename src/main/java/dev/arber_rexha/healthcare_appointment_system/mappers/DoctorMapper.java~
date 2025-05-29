package dev.arber_rexha.healthcare_appointment_system.mappers;

import dev.arber_rexha.healthcare_appointment_system.dtos.doctor.DoctorDto;
import dev.arber_rexha.healthcare_appointment_system.entities.Doctor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {SpecialityMapper.class, ClinicMapper.class})
public interface DoctorMapper {

    @Mapping(source = "specialty", target = "specialty")
    @Mapping(source = "clinic", target = "clinic")
    DoctorDto toDto(Doctor doctor);
}
