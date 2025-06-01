package dev.arber_rexha.healthcare_appointment_system.repositories;

import dev.arber_rexha.healthcare_appointment_system.entities.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {
    boolean existsByUserEmail(String email);
    List<Doctor> findByClinicId(Integer clinicId);

    Optional<Doctor> findByUserId(Integer userId);

}
