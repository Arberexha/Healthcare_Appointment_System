package dev.arber_rexha.healthcare_appointment_system.services;

import dev.arber_rexha.healthcare_appointment_system.dtos.doctor.DoctorCreateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.doctor.DoctorDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.doctor.DoctorUpdateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.slot.AvailableSlotDto;
import dev.arber_rexha.healthcare_appointment_system.entities.User;

import java.util.List;

public interface DoctorService {
    DoctorDto createDoctor(DoctorCreateDto dto, User currentUser);
    DoctorDto getDoctorById(Integer id);
    DoctorDto updateDoctor(Integer id, DoctorUpdateDto dto);
    List<DoctorDto> listAllDoctors(User currentUser);

    void deleteDoctor(Integer id);
    List<AvailableSlotDto> getAvailableSlots(Integer doctorId);

    DoctorDto getDoctorByUserId(Integer userId);
}
