package dev.arber_rexha.healthcare_appointment_system.mappers;

import dev.arber_rexha.healthcare_appointment_system.dtos.role.RoleDto;
import dev.arber_rexha.healthcare_appointment_system.entities.Role;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    RoleDto toDto(Role role);
}
