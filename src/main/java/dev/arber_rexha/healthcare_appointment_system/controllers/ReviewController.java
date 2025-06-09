package dev.arber_rexha.healthcare_appointment_system.controllers;
import dev.arber_rexha.healthcare_appointment_system.dtos.review.ReviewCreateDto;
import dev.arber_rexha.healthcare_appointment_system.services.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    public ResponseEntity<?> createReview(@Valid @RequestBody ReviewCreateDto dto) {
        reviewService.createReview(dto);
        return ResponseEntity.ok().build();
    }
}
