package dev.arber_rexha.healthcare_appointment_system.dtos.user;

import dev.arber_rexha.healthcare_appointment_system.dtos.role.RoleDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private Integer id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private Boolean enabled;
    private RoleDto role;
    private Integer age;
    private String gender;
    private Integer clinicId;
}