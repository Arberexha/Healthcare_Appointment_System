package dev.arber_rexha.healthcare_appointment_system.services.impl;

import dev.arber_rexha.healthcare_appointment_system.dtos.appointment.AppointmentCreateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.appointment.AppointmentDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.appointment.AppointmentUpdateDto;
import dev.arber_rexha.healthcare_appointment_system.entities.*;
import dev.arber_rexha.healthcare_appointment_system.exceptions.ResourceNotFound.ResourceNotFoundException;
import dev.arber_rexha.healthcare_appointment_system.mappers.AppointmentMapper;
import dev.arber_rexha.healthcare_appointment_system.repositories.*;
import dev.arber_rexha.healthcare_appointment_system.services.AppointmentService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final DoctorRepository doctorRepository;
    private final ClinicRepository clinicRepository;
    private final AppointmentMapper appointmentMapper;
    private final NotificationRepository notificationRepository;


    @Override
    public AppointmentDto createAppointment(AppointmentCreateDto dto) {
        User patient = userRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient with id " + dto.getPatientId() + " not found"));

        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor with id " + dto.getDoctorId() + " not found"));

        Clinic clinic = clinicRepository.findById(dto.getClinicId())
                .orElseThrow(() -> new ResourceNotFoundException("Clinic with id " + dto.getClinicId() + " not found"));

        boolean alreadyExists = appointmentRepository.existsByPatientIdAndClinicIdAndAppointmentDate(
                dto.getPatientId(), dto.getClinicId(), dto.getAppointmentDate());

        if (alreadyExists) {
            throw new IllegalArgumentException("You already have an appointment at this clinic at that time.");
        }

        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setClinic(clinic);
        appointment.setAppointmentDate(dto.getAppointmentDate());
        appointment.setStatus("pending");
        appointment.setNotes(dto.getNotes());

        Appointment savedAppointment = appointmentRepository.save(appointment);

        ActivityNotification notifyDoctor = new ActivityNotification();
        notifyDoctor.setType("PENDING_CONFIRMATION");
        notifyDoctor.setMessage("New appointment request from " +
                patient.getFullName() + " at " + clinic.getName() + ".");
        notifyDoctor.setRecipient(doctor.getUser());
        notifyDoctor.setAppointment(savedAppointment);
        notifyDoctor.setTimestamp(Instant.now());
        notificationRepository.save(notifyDoctor);

        return appointmentMapper.toDto(savedAppointment);
    }



    @Override
    public AppointmentDto getAppointmentById(Integer id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment with id " + id + " not found"));
        return appointmentMapper.toDto(appointment);
    }

    @Override
    public AppointmentDto updateAppointment(Integer id, AppointmentUpdateDto dto) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment with id " + id + " not found"));

        boolean statusChanged = dto.getStatus() != null && !dto.getStatus().equals(appointment.getStatus());

        if (dto.getAppointmentDate() != null) appointment.setAppointmentDate(dto.getAppointmentDate());
        if (dto.getStatus() != null) appointment.setStatus(dto.getStatus());
        if (dto.getNotes() != null) appointment.setNotes(dto.getNotes());

        Appointment updatedAppointment = appointmentRepository.save(appointment);

        // ✅ Create a notification only if status changed
        if (statusChanged) {
            // Notification for patient
            ActivityNotification patientNotification = new ActivityNotification();
            patientNotification.setType(dto.getStatus().toUpperCase());
            patientNotification.setMessage("Your appointment with Dr. " +
                    appointment.getDoctor().getUser().getFullName() +
                    " was " + dto.getStatus().toLowerCase() + ".");
            patientNotification.setRecipient(appointment.getPatient());
            patientNotification.setAppointment(appointment);
            patientNotification.setTimestamp(Instant.now());
            notificationRepository.save(patientNotification);

            // Notification for doctor
            ActivityNotification doctorNotification = new ActivityNotification();
            doctorNotification.setType(dto.getStatus().toUpperCase());
            doctorNotification.setMessage("Appointment with patient " +
                    appointment.getPatient().getFullName() +
                    " was " + dto.getStatus().toLowerCase() + ".");
            doctorNotification.setRecipient(appointment.getDoctor().getUser());
            doctorNotification.setAppointment(appointment);
            doctorNotification.setTimestamp(Instant.now());
            notificationRepository.save(doctorNotification);
        }

        return appointmentMapper.toDto(updatedAppointment);
    }


    @Override
    public List<AppointmentDto> listAllAppointments() {
        return appointmentRepository.findAll()
                .stream()
                .map(appointmentMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<AppointmentDto> listAppointmentsByDoctorId(Integer id) {
        return appointmentRepository.findByDoctorId(id)
                .stream()
                .map(appointmentMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAppointment(Integer id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment with id " + id + " not found"));

        // Notify the patient
        ActivityNotification patientNotification = new ActivityNotification();
        patientNotification.setType("CANCELLED");
        patientNotification.setMessage("Your appointment with Dr. " +
                appointment.getDoctor().getUser().getFullName() + " has been cancelled.");
        patientNotification.setRecipient(appointment.getPatient());
        patientNotification.setAppointment(appointment);
        patientNotification.setTimestamp(Instant.now());
        notificationRepository.save(patientNotification);

        // Notify the doctor
        ActivityNotification doctorNotification = new ActivityNotification();
        doctorNotification.setType("CANCELLED");
        doctorNotification.setMessage("Appointment with patient " +
                appointment.getPatient().getFullName() + " has been cancelled.");
        doctorNotification.setRecipient(appointment.getDoctor().getUser());
        doctorNotification.setAppointment(appointment);
        doctorNotification.setTimestamp(Instant.now());
        notificationRepository.save(doctorNotification);

        // Finally delete the appointment
        appointmentRepository.delete(appointment);
    }


    @Override
    public List<AppointmentDto> listAppointmentsByPatientId(Integer patientId) {
        return appointmentRepository.findByPatientId(patientId)
                .stream()
                .map(appointmentMapper::toDto)
                .collect(Collectors.toList());
    }

}
