package dev.arber_rexha.healthcare_appointment_system.controllers;

import dev.arber_rexha.healthcare_appointment_system.dtos.notifications.NotificationDto;
import dev.arber_rexha.healthcare_appointment_system.entities.ActivityNotification;
import dev.arber_rexha.healthcare_appointment_system.exceptions.ResourceNotFound.ResourceNotFoundException;
import dev.arber_rexha.healthcare_appointment_system.repositories.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationsController {
    private final NotificationRepository notificationRepository;

    @GetMapping("/user/{userId}")
    public List<NotificationDto> getUserNotifications(@PathVariable Long userId) {
        return notificationRepository.findByRecipientIdOrderByTimestampDesc(userId)
                .stream()
                .map(n -> new NotificationDto(
                        n.getId(),
                        n.getType(),
                        n.getMessage(),
                        n.getSeen(),
                        n.getTimestamp()
                ))
                .toList();
    }



    @PutMapping("/{id}/mark-as-read")
    public void markAsRead(@PathVariable Long id) {
        ActivityNotification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found"));

        notification.setSeen(true);
        notificationRepository.save(notification);
    }

}
