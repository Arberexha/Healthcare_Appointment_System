package dev.arber_rexha.healthcare_appointment_system.controllers;

import dev.arber_rexha.healthcare_appointment_system.dtos.speciality.CreateSpecialtyDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.speciality.SpecialtyDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.speciality.UpdateSpecialtyDto;
import dev.arber_rexha.healthcare_appointment_system.entities.Specialty;
import dev.arber_rexha.healthcare_appointment_system.services.SpecialtyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/specialities")
@RequiredArgsConstructor
@Validated
public class SpecialtyController {
    private final SpecialtyService specialityService;

    @GetMapping
    public ResponseEntity<List<Specialty>> findAllSpecialities() {
        return ResponseEntity.ok(specialityService.listAllSpecialities());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SpecialtyDto> findSpecialityById(@PathVariable Integer id) {
        return ResponseEntity.ok(specialityService.findbyId(id));
    }

    @PostMapping
    public ResponseEntity<SpecialtyDto> createSpeciality(@Valid @RequestBody CreateSpecialtyDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(specialityService.createSpeciality(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SpecialtyDto> updateSpeciality(@PathVariable Integer id, @Valid @RequestBody UpdateSpecialtyDto dto) {
        return ResponseEntity.ok(specialityService.updateSpeciality(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSpeciality(@PathVariable Integer id) {
        specialityService.deleteSpeciality(id);
        return ResponseEntity.noContent().build();
    }


}
