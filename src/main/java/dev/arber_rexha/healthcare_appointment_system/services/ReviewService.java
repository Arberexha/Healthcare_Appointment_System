package dev.arber_rexha.healthcare_appointment_system.services;

import dev.arber_rexha.healthcare_appointment_system.dtos.review.ReviewCreateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.review.ReviewDto;

import java.util.List;

public interface ReviewService {
    ReviewDto createReview(ReviewCreateDto dto);
    ReviewDto getReviewById(Integer id);
    List<ReviewDto> listAllReviews();
}
