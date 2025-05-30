package dev.arber_rexha.healthcare_appointment_system.exceptions.ResourceNotFound;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
