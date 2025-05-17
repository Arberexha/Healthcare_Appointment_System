package dev.arber_rexha.healthcare_appointment_system.dtos.review;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewCreateDto {
    private Integer appointmentId;
    private Integer rating;
    private String comment;
}
