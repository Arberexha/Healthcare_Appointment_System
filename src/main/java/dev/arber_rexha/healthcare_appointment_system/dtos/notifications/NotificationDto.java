package dev.arber_rexha.healthcare_appointment_system.dtos.notifications;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificationDto {
    Long id;
    String type;
    String message;
    boolean seen;
    Instant timestamp;
}

