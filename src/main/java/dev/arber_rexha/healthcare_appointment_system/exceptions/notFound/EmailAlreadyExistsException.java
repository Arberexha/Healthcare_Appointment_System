package dev.arber_rexha.healthcare_appointment_system.exceptions.notFound;

public class EmailAlreadyExistsException extends RuntimeException {
  public EmailAlreadyExistsException(String email) {
    super("Email " + email + " already exists.");
  }
}
