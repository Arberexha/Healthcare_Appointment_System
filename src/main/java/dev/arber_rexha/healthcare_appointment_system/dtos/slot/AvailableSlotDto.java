package dev.arber_rexha.healthcare_appointment_system.dtos.slot;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

@Data
@AllArgsConstructor
public class AvailableSlotDto {
    private Instant startTime;
}
