package dev.arber_rexha.healthcare_appointment_system.mappers;

import dev.arber_rexha.healthcare_appointment_system.dtos.review.ReviewDto;
import dev.arber_rexha.healthcare_appointment_system.entities.Review;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReviewMapper {

    @Mapping(source = "appointment.id", target = "appointmentId")
    ReviewDto toDto(Review review);

    // if you want reverse mapping (optional)
    @Mapping(source = "appointmentId", target = "appointment.id")
    Review toEntity(ReviewDto dto);
}

