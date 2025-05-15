package dev.arber_rexha.healthcare_appointment_system.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewDto {
    private Integer id;
    private AppointmentDto appointment;
    private Integer rating;
    private String comment;
}
