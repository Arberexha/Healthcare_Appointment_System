package dev.arber_rexha.healthcare_appointment_system.services.impl;

import dev.arber_rexha.healthcare_appointment_system.dtos.speciality.CreateSpecialtyDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.speciality.SpecialtyDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.speciality.UpdateSpecialtyDto;
import dev.arber_rexha.healthcare_appointment_system.entities.Specialty;
import dev.arber_rexha.healthcare_appointment_system.exceptions.ConflictException.ConflictException;
import dev.arber_rexha.healthcare_appointment_system.exceptions.ResourceNotFound.ResourceNotFoundException;
import dev.arber_rexha.healthcare_appointment_system.mappers.SpecialityMapper;
import dev.arber_rexha.healthcare_appointment_system.repositories.SpecialtyRepository;
import dev.arber_rexha.healthcare_appointment_system.services.SpecialtyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SpecialtyServiceImpl implements SpecialtyService {
    private final SpecialtyRepository specialityRepository;
    private final SpecialityMapper specialityMapper;


    @Override
    public SpecialtyDto findbyId(Integer id) {
        return specialityRepository.findById(id)
                .map(specialityMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Speciality with id " + id + " not found"));
    }

    @Override
    public SpecialtyDto createSpeciality(CreateSpecialtyDto dto) {
        if (specialityRepository.existsByName(dto.getName())) {
            throw new ConflictException("Speciality name already exists");
        }
        var speciality = new Specialty();
        speciality.setName(dto.getName());
        var savedSpeciality = specialityRepository.save(speciality);
        return specialityMapper.toDto(savedSpeciality);
    }

    @Override
    public SpecialtyDto updateSpeciality(Integer id, UpdateSpecialtyDto dto) {
        var speciality = specialityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Speciality with id " + id + " not found"));
        speciality.setName(dto.getName());
        var updatedSpeciality = specialityRepository.save(speciality);
        return specialityMapper.toDto(updatedSpeciality);
    }

    @Override
    public void deleteSpeciality(Integer id) {
        var speciality = specialityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Speciality with id " + id + " not found"));
        specialityRepository.delete(speciality);

    }

    @Override
    public List<Specialty> listAllSpecialities() {
        return specialityRepository.findAll();
    }
}
