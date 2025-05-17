package dev.arber_rexha.healthcare_appointment_system.repositories;

import dev.arber_rexha.healthcare_appointment_system.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Integer> {
    Optional<Role> findByName(String name);

    boolean existsByName(String attr0);
}
