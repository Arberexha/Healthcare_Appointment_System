package dev.arber_rexha.healthcare_appointment_system.repositories;

import dev.arber_rexha.healthcare_appointment_system.entities.Appointment;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.Collection;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {
    Collection<Appointment> findByDoctorId(Integer id);
    Collection<Appointment> findByPatientId(Integer patientId);
    List<Appointment> findByDoctorIdAndAppointmentDateBetween(Integer doctorId, Instant start, Instant end);

    boolean existsByPatientIdAndClinicIdAndAppointmentDate(@NotNull Integer patientId, @NotNull Integer clinicId, @NotNull @Future Instant appointmentDate);
}
