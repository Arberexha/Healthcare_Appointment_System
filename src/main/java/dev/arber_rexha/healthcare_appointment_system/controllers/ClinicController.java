package dev.arber_rexha.healthcare_appointment_system.controllers;

import dev.arber_rexha.healthcare_appointment_system.dtos.clinic.ClinicCreateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.clinic.ClinicDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.clinic.ClinicUpdateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.doctor.DoctorDto;
import dev.arber_rexha.healthcare_appointment_system.services.ClinicService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clinics")
@RequiredArgsConstructor
@Validated
public class ClinicController {
    private final ClinicService clinicService;

    @GetMapping
    public ResponseEntity<List<ClinicDto>> listAllClinics() {
        return ResponseEntity.ok(clinicService.listAllClinics());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClinicDto> getClinicById(@PathVariable Integer id) {
        return ResponseEntity.ok(clinicService.getClinicById(id));
    }

    @PostMapping
    public ResponseEntity<ClinicDto> createClinic(@Valid @RequestBody ClinicCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clinicService.createClinic(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClinicDto> updateClinic(@PathVariable Integer id, @Valid @RequestBody ClinicUpdateDto dto) {
        return ResponseEntity.ok(clinicService.updateClinic(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClinic(@PathVariable Integer id) {
        clinicService.deleteClinic(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/doctors")
    public ResponseEntity<List<DoctorDto>> getDoctorsByClinicId(@PathVariable Integer id) {
        return ResponseEntity.ok(clinicService.getDoctorsByClinicId(id));
    }

}
