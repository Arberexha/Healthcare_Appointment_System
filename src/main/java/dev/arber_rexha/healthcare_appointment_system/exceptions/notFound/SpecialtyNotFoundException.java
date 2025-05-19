package dev.arber_rexha.healthcare_appointment_system.exceptions.notFound;

public class SpecialtyNotFoundException extends RuntimeException{
    public SpecialtyNotFoundException(String id) {
        super("Specialty with id " + id + " was not found.");
    }
}
