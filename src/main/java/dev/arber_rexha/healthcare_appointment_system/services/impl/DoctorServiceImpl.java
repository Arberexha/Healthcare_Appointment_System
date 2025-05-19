package dev.arber_rexha.healthcare_appointment_system.services.impl;

import dev.arber_rexha.healthcare_appointment_system.dtos.doctor.DoctorCreateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.doctor.DoctorDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.doctor.DoctorUpdateDto;
import dev.arber_rexha.healthcare_appointment_system.entities.Clinic;
import dev.arber_rexha.healthcare_appointment_system.entities.Doctor;
import dev.arber_rexha.healthcare_appointment_system.entities.Specialty;
import dev.arber_rexha.healthcare_appointment_system.exceptions.notFound.ClinicNotFoundException;
import dev.arber_rexha.healthcare_appointment_system.exceptions.notFound.DoctorNotFoundException;
import dev.arber_rexha.healthcare_appointment_system.exceptions.notFound.EmailAlreadyExistsException;
import dev.arber_rexha.healthcare_appointment_system.exceptions.notFound.SpecialtyNotFoundException;
import dev.arber_rexha.healthcare_appointment_system.mappers.DoctorMapper;
import dev.arber_rexha.healthcare_appointment_system.repositories.ClinicRepository;
import dev.arber_rexha.healthcare_appointment_system.repositories.DoctorRepository;
import dev.arber_rexha.healthcare_appointment_system.repositories.SpecialtyRepository;
import dev.arber_rexha.healthcare_appointment_system.services.DoctorService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final SpecialtyRepository specialtyRepository;
    private final ClinicRepository clinicRepository;
    private final DoctorMapper doctorMapper;  // Inject mapper here

    @Override
    public DoctorDto createDoctor(DoctorCreateDto dto) {
        if (doctorRepository.existsByEmail(dto.getEmail())) {
            throw new EmailAlreadyExistsException(dto.getEmail());
        }

        Specialty specialty = specialtyRepository.findById(dto.getSpecialtyId())
                .orElseThrow(() -> new SpecialtyNotFoundException("Specialty with id " + dto.getSpecialtyId() + " not found"));

        Clinic clinic = clinicRepository.findById(dto.getClinicId())
                .orElseThrow(() -> new ClinicNotFoundException("Clinic with id " + dto.getClinicId() + " not found"));

        Doctor doctor = new Doctor();
        doctor.setFullName(dto.getFullName());
        doctor.setEmail(dto.getEmail());
        doctor.setPhoneNumber(dto.getPhoneNumber());
        doctor.setSpecialty(specialty);
        doctor.setClinic(clinic);
        doctor.setAvailable(true);

        Doctor savedDoctor = doctorRepository.save(doctor);
        return doctorMapper.toDto(savedDoctor);  // Use mapper here
    }

    @Override
    public DoctorDto getDoctorById(Integer id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new DoctorNotFoundException("Doctor not found with id " + id + " not found for this doctor"));
        return doctorMapper.toDto(doctor);  // Use mapper here
    }

    @Override
    public DoctorDto updateDoctor(Integer id, DoctorUpdateDto dto) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new DoctorNotFoundException("Doctor not found with id " + id + " not found for this doctor"));

        if (dto.getFullName() != null) doctor.setFullName(dto.getFullName());
        if (dto.getPhoneNumber() != null) doctor.setPhoneNumber(dto.getPhoneNumber());
        if (dto.getAvailable() != null) doctor.setAvailable(dto.getAvailable());

        Doctor updatedDoctor = doctorRepository.save(doctor);
        return doctorMapper.toDto(updatedDoctor);  // Use mapper here
    }

    @Override
    public List<DoctorDto> listAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(doctorMapper::toDto)  // Use mapper here
                .collect(Collectors.toList());
    }

    @Override
    public void deleteDoctor(Integer id) {
        var doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new DoctorNotFoundException("Doctor not found with id " + id + " not found for this doctor"));
        doctorRepository.delete(doctor);
    }


}
