package dev.arber_rexha.healthcare_appointment_system.services;

import dev.arber_rexha.healthcare_appointment_system.dtos.appointment.AppointmentCreateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.appointment.AppointmentDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.appointment.AppointmentUpdateDto;

import java.util.List;

public interface AppointmentService {
    AppointmentDto createAppointment(AppointmentCreateDto dto);
    AppointmentDto getAppointmentById(Integer id);
    AppointmentDto updateAppointment(Integer id, AppointmentUpdateDto dto);
    List<AppointmentDto> listAllAppointments();

    List<AppointmentDto> listAppointmentsByDoctorId(Integer id);

    void deleteAppointment(Integer id);
    List<AppointmentDto> listAppointmentsByPatientId(Integer patientId);

}
