package dev.arber_rexha.healthcare_appointment_system.dtos.clinic;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClinicDto {
    private Integer id;
    private String name;
    private String address;
    private String phoneNumber;
}
