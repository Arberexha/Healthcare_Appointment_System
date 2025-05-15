package dev.arber_rexha.healthcare_appointment_system.repositories;

import dev.arber_rexha.healthcare_appointment_system.entities.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {
    // You can add custom query methods if needed later
}
