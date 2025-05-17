package dev.arber_rexha.healthcare_appointment_system.exceptions.speciality;

public class SpecialtyNotFoundException extends RuntimeException{
    public SpecialtyNotFoundException(String message) {
        super(message);
    }
}
