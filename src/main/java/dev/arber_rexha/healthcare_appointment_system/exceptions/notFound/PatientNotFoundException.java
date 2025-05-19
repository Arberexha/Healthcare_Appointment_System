package dev.arber_rexha.healthcare_appointment_system.exceptions.notFound;

public class PatientNotFoundException extends RuntimeException {
  public PatientNotFoundException(String id) {
    super("Patient with id " + id + " was not found.");
  }
}
