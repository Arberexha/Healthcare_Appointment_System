package dev.arber_rexha.healthcare_appointment_system.repositories;

import dev.arber_rexha.healthcare_appointment_system.entities.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {
    Collection<Appointment> findByDoctorId(Integer id);
    // You can add custom query methods if needed later
    Collection<Appointment> findByPatientId(Integer patientId);
}
