package dev.arber_rexha.healthcare_appointment_system.services.impl;

import dev.arber_rexha.healthcare_appointment_system.dtos.doctor.DoctorCreateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.doctor.DoctorDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.doctor.DoctorUpdateDto;
import dev.arber_rexha.healthcare_appointment_system.entities.*;
import dev.arber_rexha.healthcare_appointment_system.exceptions.ResourceNotFound.ResourceNotFoundException;
import dev.arber_rexha.healthcare_appointment_system.mappers.DoctorMapper;
import dev.arber_rexha.healthcare_appointment_system.repositories.ClinicRepository;
import dev.arber_rexha.healthcare_appointment_system.repositories.DoctorRepository;
import dev.arber_rexha.healthcare_appointment_system.repositories.SpecialtyRepository;
import dev.arber_rexha.healthcare_appointment_system.repositories.UserRepository;
import dev.arber_rexha.healthcare_appointment_system.services.DoctorService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final SpecialtyRepository specialtyRepository;
    private final ClinicRepository clinicRepository;
    private final UserRepository userRepository;
    private final DoctorMapper doctorMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public DoctorDto createDoctor(DoctorCreateDto dto, User currentUser) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        // ⛔ Restrict receptionists to their clinic only
        if (currentUser.getRole() == Role.RECEPTIONIST) {
            if (currentUser.getClinic() == null || !currentUser.getClinic().getId().equals(dto.getClinicId())) {
                throw new SecurityException("Receptionists can only create doctors for their assigned clinic.");
            }
        }

        Specialty specialty = specialtyRepository.findById(dto.getSpecialtyId())
                .orElseThrow(() -> new ResourceNotFoundException("Specialty with id " + dto.getSpecialtyId() + " not found"));

        Clinic clinic = clinicRepository.findById(dto.getClinicId())
                .orElseThrow(() -> new ResourceNotFoundException("Clinic with id " + dto.getClinicId() + " not found"));

        // Create User with DOCTOR role
        User user = new User();
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setPhoneNumber(dto.getPhoneNumber());
        user.setRole(Role.DOCTOR);
        user.setEnabled(true);
        user.setClinic(clinic); // 💡 Don't forget to set the clinic
        userRepository.save(user);

        // Create Doctor entity
        Doctor doctor = new Doctor();
        doctor.setUser(user);
        doctor.setSpecialty(specialty);
        doctor.setClinic(clinic);
        doctor.setAvailable(true);

        Doctor savedDoctor = doctorRepository.save(doctor);
        return doctorMapper.toDto(savedDoctor);
    }



    @Override
    public DoctorDto getDoctorById(Integer id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor with id " + id + " not found"));
        return doctorMapper.toDto(doctor);
    }

    @Override
    public DoctorDto updateDoctor(Integer id, DoctorUpdateDto dto) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor with id " + id + " not found"));

        if (dto.getFullName() != null && doctor.getUser() != null) {
            doctor.getUser().setFullName(dto.getFullName());
        }
        if (dto.getPhoneNumber() != null && doctor.getUser() != null) {
            doctor.getUser().setPhoneNumber(dto.getPhoneNumber());
        }
        if (dto.getAvailable() != null) {
            doctor.setAvailable(dto.getAvailable());
        }

        // Save updated User and Doctor
        userRepository.save(doctor.getUser());
        Doctor updatedDoctor = doctorRepository.save(doctor);
        return doctorMapper.toDto(updatedDoctor);
    }

    @Override
    public List<DoctorDto> listAllDoctors(User currentUser) {
        List<Doctor> doctors;

        if (currentUser.getRole() == Role.RECEPTIONIST) {
            if (currentUser.getClinic() == null) {
                throw new IllegalStateException("Receptionist has no clinic assigned.");
            }

            doctors = doctorRepository.findByClinicId(currentUser.getClinic().getId());
        } else {
            doctors = doctorRepository.findAll();
        }

        return doctors.stream()
                .map(doctorMapper::toDto)
                .collect(Collectors.toList());
    }


    @Override
    public void deleteDoctor(Integer id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor with id " + id + " not found"));
        doctorRepository.delete(doctor);
        if (doctor.getUser() != null) {
            userRepository.delete(doctor.getUser());
        }
    }

    @Override
    public DoctorDto getDoctorByUserId(Integer userId) {
        Doctor doctor = doctorRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor with user id " + userId + " not found"));
        return doctorMapper.toDto(doctor);
    }

}
