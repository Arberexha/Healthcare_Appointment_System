package dev.arber_rexha.healthcare_appointment_system.mappers;

import dev.arber_rexha.healthcare_appointment_system.dtos.RoleDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.user.UserDto;
import dev.arber_rexha.healthcare_appointment_system.entities.Role;
import dev.arber_rexha.healthcare_appointment_system.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {RoleMapper.class})
public interface UserMapper {

    // Maps User entity to UserDto
    // Map role entity's name to role String in UserDto
    @Mapping(source = "role", target = "role")
    UserDto toDto(User user);


    // You can add more mappings if needed, e.g. createDtoToEntity etc.
}
