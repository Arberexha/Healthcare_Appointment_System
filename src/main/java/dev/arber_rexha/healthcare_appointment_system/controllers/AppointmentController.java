package dev.arber_rexha.healthcare_appointment_system.controllers;

import dev.arber_rexha.healthcare_appointment_system.dtos.appointment.AppointmentCreateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.appointment.AppointmentDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.appointment.AppointmentUpdateDto;
import dev.arber_rexha.healthcare_appointment_system.entities.Appointment;
import dev.arber_rexha.healthcare_appointment_system.repositories.AppointmentRepository;
import dev.arber_rexha.healthcare_appointment_system.services.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/appointments")
@RequiredArgsConstructor
@Validated
public class AppointmentController {
    private final AppointmentService appointmentService;
    private final AppointmentRepository appointmentRepository;

    @GetMapping
    public ResponseEntity<List<AppointmentDto>> listAllAppointments() {
        return ResponseEntity.ok(appointmentService.listAllAppointments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppointmentDto> getAppointmentById(@PathVariable Integer id) {
        return ResponseEntity.ok(appointmentService.getAppointmentById(id));
    }

    @GetMapping("/doctors/{id}")
    public ResponseEntity<List<AppointmentDto>> listAppointmentsByDoctorId(@PathVariable Integer id) {
        List<AppointmentDto> appointments = appointmentService.listAppointmentsByDoctorId(id);
        return ResponseEntity.ok(appointments);
    }

    @PostMapping
    public ResponseEntity<AppointmentDto> createAppointment(@Valid @RequestBody AppointmentCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(appointmentService.createAppointment(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AppointmentDto> updateAppointment(@PathVariable Integer id, @Valid @RequestBody AppointmentUpdateDto dto) {
        return ResponseEntity.ok(appointmentService.updateAppointment(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Integer id) {
        appointmentService.deleteAppointment(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/patients/{id}")
    public ResponseEntity<List<AppointmentDto>> listAppointmentsByPatientId(@PathVariable Integer id) {
        List<AppointmentDto> appointments = appointmentService.listAppointmentsByPatientId(id);
        return ResponseEntity.ok(appointments);
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<?> cancelAppointment(@PathVariable Integer id) {
        try {
            System.out.println("Cancelling appointment with ID: " + id);
            Optional<Appointment> optionalAppointment = appointmentRepository.findById(id);
            if (optionalAppointment.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Appointment not found.");
            }

            AppointmentUpdateDto dto = new AppointmentUpdateDto();
            dto.setStatus("cancelled");

            appointmentService.updateAppointment(id, dto); // ✅ triggers notification

            return ResponseEntity.ok("Appointment cancelled.");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Internal server error: " + e.getMessage());
        }
    }

}
