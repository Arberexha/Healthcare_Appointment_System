package dev.arber_rexha.healthcare_appointment_system.services.impl;

import dev.arber_rexha.healthcare_appointment_system.dtos.user.UserCreateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.user.UserDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.user.UserRequestRegistrationDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.user.UserUpdateDto;
import dev.arber_rexha.healthcare_appointment_system.entities.Clinic;
import dev.arber_rexha.healthcare_appointment_system.entities.Role;
import dev.arber_rexha.healthcare_appointment_system.entities.User;
import dev.arber_rexha.healthcare_appointment_system.exceptions.ConflictException.ConflictException;
import dev.arber_rexha.healthcare_appointment_system.exceptions.ResourceNotFound.ResourceNotFoundException;
import dev.arber_rexha.healthcare_appointment_system.mappers.UserMapper;
import dev.arber_rexha.healthcare_appointment_system.repositories.ClinicRepository;
import dev.arber_rexha.healthcare_appointment_system.repositories.UserRepository;
import dev.arber_rexha.healthcare_appointment_system.services.UserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ClinicRepository clinicRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails register(UserRequestRegistrationDto dto) {
        User user = User.builder()
                .fullName(dto.getName() + " " + dto.getSurname())
                .email(dto.getEmail())
                .phoneNumber(dto.getPhoneNumber())
                .password(passwordEncoder.encode(dto.getPassword()))
                .role(Role.PATIENT)
                .enabled(true)
                .age(dto.getAge())
                .gender(dto.getGender())
                .build();

        userRepository.save(user);

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole().name())
                .build();
    }

    @Override
    public UserDto createUser(UserCreateDto dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new ConflictException("Email already exists");
        }

        Role role;
        try {
            role = Role.valueOf(dto.getRole().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new EntityNotFoundException("Invalid role: " + dto.getRole());
        }

        User user = new User();
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setPhoneNumber(dto.getPhoneNumber());
        user.setRole(role);
        user.setEnabled(true);


        if ((role == Role.RECEPTIONIST || role == Role.DOCTOR) && dto.getClinicId() != null) {
            Clinic clinic = clinicRepository.findById(dto.getClinicId())
                    .orElseThrow(() -> new EntityNotFoundException("Clinic not found"));
            user.setClinic(clinic);
        }

        User savedUser = userRepository.save(user);
        return userMapper.toDto(savedUser);
    }

    @Override
    public UserDto getUserById(Integer id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));
        return userMapper.toDto(user);
    }

    @Override
    public UserDto updateUser(Integer id, UserUpdateDto dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));

        if (dto.getFullName() != null) user.setFullName(dto.getFullName());
        if (dto.getPhoneNumber() != null) user.setPhoneNumber(dto.getPhoneNumber());
        if (dto.getEnabled() != null) user.setEnabled(dto.getEnabled());
        if (dto.getClinicId() != null) {
            Clinic clinic = clinicRepository.findById(dto.getClinicId())
                    .orElseThrow(() -> new EntityNotFoundException("Clinic not found"));
            user.setClinic(clinic);
        }

        User updatedUser = userRepository.save(user);
        return userMapper.toDto(updatedUser);
    }

    @Override
    public List<UserDto> listAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteUser(Integer id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));
        userRepository.delete(user);
    }
}
