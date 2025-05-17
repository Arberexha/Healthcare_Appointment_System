package dev.arber_rexha.healthcare_appointment_system.services;

import dev.arber_rexha.healthcare_appointment_system.dtos.role.CreateRoleDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.role.RoleDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.role.UpdateRoleDto;

import java.util.List;

public interface RoleService {
    RoleDto findbyId(Integer id);
    RoleDto createRole(CreateRoleDto roleDto);
    RoleDto updateRole(Integer id, UpdateRoleDto roleDto);
    void deleteRole(Integer id);
    List<RoleDto> listAllRoles();
}
