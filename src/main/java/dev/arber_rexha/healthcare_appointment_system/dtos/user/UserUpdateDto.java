package dev.arber_rexha.healthcare_appointment_system.dtos.user;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserUpdateDto {

    @Size(max = 100)
    private String fullName;

    @Size(max = 20)
    private String phoneNumber;

    private Boolean enabled;

    private Integer clinicId;

}
