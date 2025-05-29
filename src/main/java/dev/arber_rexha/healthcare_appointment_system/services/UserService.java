package dev.arber_rexha.healthcare_appointment_system.services;

import dev.arber_rexha.healthcare_appointment_system.dtos.user.UserCreateDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.user.UserDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.user.UserRequestRegistrationDto;
import dev.arber_rexha.healthcare_appointment_system.dtos.user.UserUpdateDto;
import dev.arber_rexha.healthcare_appointment_system.entities.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

public interface UserService {
    UserDto createUser(UserCreateDto dto);
    UserDto getUserById(Integer id);
    UserDto updateUser(Integer id, UserUpdateDto dto);
    List<UserDto> listAllUsers();
    UserDetails register(UserRequestRegistrationDto dto);

    void deleteUser(Integer id);
}
