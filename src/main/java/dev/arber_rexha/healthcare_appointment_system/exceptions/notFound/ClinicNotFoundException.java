package dev.arber_rexha.healthcare_appointment_system.exceptions.notFound;

public class ClinicNotFoundException extends RuntimeException {
  public ClinicNotFoundException(String id) {
    super("Clinic with id " + id + " was not found.");
  }
}
