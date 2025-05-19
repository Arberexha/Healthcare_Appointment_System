package dev.arber_rexha.healthcare_appointment_system.exceptions.notFound;

public class PatientNotFoundException extends RuntimeException {
    public PatientNotFoundException(String message) {
        super(message);
    }
}