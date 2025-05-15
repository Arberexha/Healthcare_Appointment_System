package dev.arber_rexha.healthcare_appointment_system.mappers;

import dev.arber_rexha.healthcare_appointment_system.dtos.appointment.AppointmentDto;
import dev.arber_rexha.healthcare_appointment_system.entities.Appointment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {UserMapper.class, DoctorMapper.class, ClinicMapper.class})
public interface AppointmentMapper {

    @Mapping(source = "patient", target = "patient")
    @Mapping(source = "doctor", target = "doctor")
    @Mapping(source = "clinic", target = "clinic")
    AppointmentDto toDto(Appointment appointment);

    // Optionally you can add other mappings like createDtoToEntity etc.
}
