package dev.arber_rexha.healthcare_appointment_system.dtos.review;

import dev.arber_rexha.healthcare_appointment_system.dtos.appointment.AppointmentDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewDto {
    private Integer id;
    private Integer appointmentId;
    private Integer rating;
    private String comment;
}
