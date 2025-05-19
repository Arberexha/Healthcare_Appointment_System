package dev.arber_rexha.healthcare_appointment_system.exceptions.notFound;

public class DoctorNotFoundException extends RuntimeException {
  public DoctorNotFoundException(String id) {
    super("Doctor with id " + id + " was not found.");
  }
}
