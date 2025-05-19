package dev.arber_rexha.healthcare_appointment_system.exceptions.notFound;

public class AppointmentNotFoundException extends RuntimeException {
  public AppointmentNotFoundException(String id) {
    super("Appointment with id " + id + " was not found.");
  }
}
