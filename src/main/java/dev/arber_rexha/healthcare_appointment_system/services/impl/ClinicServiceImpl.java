package dev.arber_rexha.healthcare_appointment_system.services.impl;

import dev.arber_rexha.healthcare_appointment_system.dtos.clinic.ClinicCreateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.clinic.ClinicDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.clinic.ClinicUpdateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.doctor.DoctorDto;
import dev.arber_rexha.healthcare_appointment_system.entities.Clinic;
import dev.arber_rexha.healthcare_appointment_system.entities.Doctor;
import dev.arber_rexha.healthcare_appointment_system.exceptions.ConflictException.ConflictException;
import dev.arber_rexha.healthcare_appointment_system.exceptions.ResourceNotFound.ResourceNotFoundException;
import dev.arber_rexha.healthcare_appointment_system.mappers.ClinicMapper;
import dev.arber_rexha.healthcare_appointment_system.mappers.DoctorMapper;
import dev.arber_rexha.healthcare_appointment_system.repositories.ClinicRepository;
import dev.arber_rexha.healthcare_appointment_system.repositories.DoctorRepository;
import dev.arber_rexha.healthcare_appointment_system.services.ClinicService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClinicServiceImpl implements ClinicService {

    private final ClinicRepository clinicRepository;
    private final ClinicMapper clinicMapper;
    private final DoctorMapper doctorMapper;
    private final DoctorRepository doctorRepository;

    @Override
    public ClinicDto createClinic(ClinicCreateDto dto) {
        if (clinicRepository.existsByName(dto.getName())) {
            throw new ConflictException("Clinic name already exists");
        }

        Clinic clinic = new Clinic();
        clinic.setName(dto.getName());
        clinic.setAddress(dto.getAddress());
        clinic.setPhoneNumber(dto.getPhoneNumber());

        Clinic savedClinic = clinicRepository.save(clinic);
        return clinicMapper.toDto(savedClinic);  // Use mapper here
    }

    @Override
    public ClinicDto getClinicById(Integer id) {
        Clinic clinic = clinicRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Clinic with id " + id + " not found"));
        return clinicMapper.toDto(clinic);  // Use mapper here
    }

    @Override
    public ClinicDto updateClinic(Integer id, ClinicUpdateDto dto) {
        Clinic clinic = clinicRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Clinic with id " + id + " not found"));

        if (dto.getName() != null) clinic.setName(dto.getName());
        if (dto.getAddress() != null) clinic.setAddress(dto.getAddress());
        if (dto.getPhoneNumber() != null) clinic.setPhoneNumber(dto.getPhoneNumber());

        Clinic updatedClinic = clinicRepository.save(clinic);
        return clinicMapper.toDto(updatedClinic);  // Use mapper here
    }

    @Override
    public List<ClinicDto> listAllClinics() {
        return clinicRepository.findAll()
                .stream()
                .map(clinicMapper::toDto)  // Use mapper here
                .collect(Collectors.toList());
    }

    @Override
    public void deleteClinic(Integer id) {
        var clinic = clinicRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Clinic with id " + id + " not found"));
        clinicRepository.delete(clinic);
    }

    @Override
    public List<DoctorDto> getDoctorsByClinicId(Integer clinicId) {
        List<Doctor> doctors = doctorRepository.findByClinicId(clinicId);
        return doctors.stream()
                .map(doctorMapper::toDto)
                .collect(Collectors.toList());
    }
}
