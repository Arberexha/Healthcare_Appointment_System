package dev.arber_rexha.healthcare_appointment_system.services.impl;

import dev.arber_rexha.healthcare_appointment_system.dtos.review.ReviewCreateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.review.ReviewDto;
import dev.arber_rexha.healthcare_appointment_system.entities.Appointment;
import dev.arber_rexha.healthcare_appointment_system.entities.Review;
import dev.arber_rexha.healthcare_appointment_system.exceptions.notFound.AppointmentNotFoundException;
import dev.arber_rexha.healthcare_appointment_system.exceptions.notFound.ReviewNotFoundException;
import dev.arber_rexha.healthcare_appointment_system.mappers.ReviewMapper;
import dev.arber_rexha.healthcare_appointment_system.repositories.AppointmentRepository;
import dev.arber_rexha.healthcare_appointment_system.repositories.ReviewRepository;
import dev.arber_rexha.healthcare_appointment_system.services.ReviewService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final AppointmentRepository appointmentRepository;
    private final ReviewMapper reviewMapper;

    @Override
    public ReviewDto createReview(ReviewCreateDto dto) {
        Appointment appointment = appointmentRepository.findById(dto.getAppointmentId())
                .orElseThrow(() -> new AppointmentNotFoundException("Appointment with id " + dto.getAppointmentId() + " not found"));

        Review review = new Review();
        review.setAppointment(appointment);
        review.setRating(dto.getRating());
        review.setComment(dto.getComment());

        Review savedReview = reviewRepository.save(review);
        return reviewMapper.toDto(savedReview);
    }

    @Override
    public ReviewDto getReviewById(Integer id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new ReviewNotFoundException("Review with id " + id + " not found"));
        return reviewMapper.toDto(review);
    }

    @Override
    public List<ReviewDto> listAllReviews() {
        return reviewRepository.findAll()
                .stream()
                .map(reviewMapper::toDto)
                .collect(Collectors.toList());
    }
}
