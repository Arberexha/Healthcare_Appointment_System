package dev.arber_rexha.healthcare_appointment_system.controllers;

import dev.arber_rexha.healthcare_appointment_system.dtos.doctor.DoctorCreateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.doctor.DoctorDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.doctor.DoctorUpdateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.slot.AvailableSlotDto;
import dev.arber_rexha.healthcare_appointment_system.security.AppUserDetails;
import dev.arber_rexha.healthcare_appointment_system.services.DoctorService;
import jakarta.persistence.PreUpdate;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/doctors")
@RequiredArgsConstructor
@Validated
public class DoctorController {
    private final DoctorService doctorService;

    @GetMapping
    public ResponseEntity<List<DoctorDto>> listAllDoctors(@AuthenticationPrincipal AppUserDetails userDetails) {
        return ResponseEntity.ok(doctorService.listAllDoctors(userDetails.getUser()));
    }


    @GetMapping("/{id}")
    public ResponseEntity<DoctorDto> findDoctorById(@PathVariable Integer id) {
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    @PostMapping
    public ResponseEntity<DoctorDto> createDoctor(@Valid @RequestBody DoctorCreateDto dto,
                                                  @AuthenticationPrincipal AppUserDetails userDetails) {
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.createDoctor(dto, userDetails.getUser()));
    }


    @PutMapping("/{id}")
    public ResponseEntity<DoctorDto> updateDoctor(@PathVariable Integer id, @Valid @RequestBody DoctorUpdateDto dto) {
        return ResponseEntity.ok(doctorService.updateDoctor(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Integer id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<DoctorDto> getDoctorByUserId(@PathVariable Integer userId) {
        DoctorDto doctorDto = doctorService.getDoctorByUserId(userId);
        return ResponseEntity.ok(doctorDto);
    }

    @GetMapping("/{doctorId}/available-slots")
    public ResponseEntity<List<AvailableSlotDto>> getAvailableSlots(@PathVariable Integer doctorId) {
        List<AvailableSlotDto> slots = doctorService.getAvailableSlots(doctorId);
        return ResponseEntity.ok(slots);
    }






}
