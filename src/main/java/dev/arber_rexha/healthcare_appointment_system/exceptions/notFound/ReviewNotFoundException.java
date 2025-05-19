package dev.arber_rexha.healthcare_appointment_system.exceptions.notFound;

public class ReviewNotFoundException extends RuntimeException {
    public ReviewNotFoundException(String id) {
        super("Review with id " + id + " was not found.");
    }
}
