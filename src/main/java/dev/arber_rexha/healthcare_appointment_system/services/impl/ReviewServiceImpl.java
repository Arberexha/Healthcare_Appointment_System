package dev.arber_rexha.healthcare_appointment_system.services.impl;

import dev.arber_rexha.healthcare_appointment_system.dtos.review.ReviewCreateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.review.ReviewDto;
import dev.arber_rexha.healthcare_appointment_system.entities.Appointment;
import dev.arber_rexha.healthcare_appointment_system.entities.Review;
import dev.arber_rexha.healthcare_appointment_system.entities.ActivityNotification;
import dev.arber_rexha.healthcare_appointment_system.exceptions.ResourceNotFound.ResourceNotFoundException;
import dev.arber_rexha.healthcare_appointment_system.mappers.ReviewMapper;
import dev.arber_rexha.healthcare_appointment_system.repositories.AppointmentRepository;
import dev.arber_rexha.healthcare_appointment_system.repositories.NotificationRepository;
import dev.arber_rexha.healthcare_appointment_system.repositories.ReviewRepository;
import dev.arber_rexha.healthcare_appointment_system.services.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final AppointmentRepository appointmentRepository;
    private final NotificationRepository notificationRepository;
    private final ReviewMapper reviewMapper;

    @Override
    public ReviewDto createReview(ReviewCreateDto dto) {
        Appointment appointment = appointmentRepository.findById(dto.getAppointmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Appointment with id " + dto.getAppointmentId() + " not found"));

        // 1. Save the review
        Review review = new Review();
        review.setAppointment(appointment);
        review.setRating(dto.getRating());
        review.setComment(dto.getComment());
        Review savedReview = reviewRepository.save(review);

        // 2. Send notification to doctor
        ActivityNotification notification = new ActivityNotification();
        notification.setRecipient(appointment.getDoctor().getUser());
        notification.setType("REVIEW");
        notification.setMessage("You received a new review from " + appointment.getPatient().getFullName() + ". Rating: " + dto.getRating() + "/5 ⭐");
        notification.setSeen(false);
        notification.setTimestamp(Instant.now());
        notificationRepository.save(notification);

        return reviewMapper.toDto(savedReview);
    }

    @Override
    public ReviewDto getReviewById(Integer id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review with id " + id + " not found"));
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
