package dev.arber_rexha.healthcare_appointment_system.services.impl;

import dev.arber_rexha.healthcare_appointment_system.dtos.role.CreateRoleDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.role.RoleDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.role.UpdateRoleDto;
import dev.arber_rexha.healthcare_appointment_system.entities.Role;
import dev.arber_rexha.healthcare_appointment_system.mappers.RoleMapper;
import dev.arber_rexha.healthcare_appointment_system.repositories.RoleRepository;
import dev.arber_rexha.healthcare_appointment_system.services.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {
    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;
    @Override
    public RoleDto findbyId(Integer id) {
        return roleRepository.findById(id)
                .map(roleMapper::toDto)
                .orElse(null);
    }

    @Override
    public RoleDto createRole(CreateRoleDto roleDto) {
        if (roleRepository.existsByName(roleDto.getName())){
            throw new IllegalArgumentException("Role name already exists");
        }
            var role = new Role();
            role.setName(roleDto.getName());
            var savedRole = roleRepository.save(role);
            return roleMapper.toDto(savedRole);

    }

    @Override
    public RoleDto updateRole(Integer id, UpdateRoleDto roleDto) {
        if (roleRepository.existsByName(roleDto.getName())){
            throw new IllegalArgumentException("Role name already exists");}

        var role = roleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Role not found"));
        role.setName(roleDto.getName());
        var updatedRole = roleRepository.save(role);
        return roleMapper.toDto(updatedRole);

    }

    @Override
    public void deleteRole(Integer id) {
        var role = roleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Role not found"));
        roleRepository.delete(role);

    }

    @Override
    public List<RoleDto> listAllRoles() {
        return roleRepository.findAll()
                .stream()
                .map(roleMapper::toDto)
                .collect(Collectors.toList());
    }

}
