package dev.arber_rexha.healthcare_appointment_system.services;

import dev.arber_rexha.healthcare_appointment_system.dtos.user.UserCreateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.user.UserDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.user.UserUpdateDto;

import java.util.List;

public interface UserService {
    UserDto createUser(UserCreateDto dto);
    UserDto getUserById(Integer id);
    UserDto updateUser(Integer id, UserUpdateDto dto);
    List<UserDto> listAllUsers();

    void deleteUser(Integer id);
}
