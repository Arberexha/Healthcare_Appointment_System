package dev.arber_rexha.healthcare_appointment_system.services.impl;

import dev.arber_rexha.healthcare_appointment_system.dtos.role.RoleDto;
import dev.arber_rexha.healthcare_appointment_system.entities.Role;
import dev.arber_rexha.healthcare_appointment_system.services.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Arrays;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    @Override
    public List<RoleDto> listAllRoles() {
        return Arrays.stream(Role.values())
                .map(role -> new RoleDto(role.name()))
                .collect(Collectors.toList());
    }
}
