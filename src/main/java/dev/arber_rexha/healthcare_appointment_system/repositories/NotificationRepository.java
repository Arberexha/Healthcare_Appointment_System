package dev.arber_rexha.healthcare_appointment_system.repositories;

import dev.arber_rexha.healthcare_appointment_system.entities.ActivityNotification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<ActivityNotification, Long> {
    List<ActivityNotification> findByRecipientIdOrderByTimestampDesc(Long recipientId);
}
