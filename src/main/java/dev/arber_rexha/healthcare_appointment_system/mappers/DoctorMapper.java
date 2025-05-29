package dev.arber_rexha.healthcare_appointment_system.mappers;

import dev.arber_rexha.healthcare_appointment_system.dtos.doctor.DoctorDto;
import dev.arber_rexha.healthcare_appointment_system.entities.Doctor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring", uses = {SpecialityMapper.class, ClinicMapper.class})
public interface DoctorMapper {

    @Mapping(source = "specialty", target = "specialty")
    @Mapping(source = "clinic", target = "clinic")
    @Mapping(source = "user.fullName", target = "fullName")
    @Mapping(source = "user.email", target = "email")
    @Mapping(source = "user.phoneNumber", target = "phoneNumber")
    DoctorDto toDto(Doctor doctor);
}
