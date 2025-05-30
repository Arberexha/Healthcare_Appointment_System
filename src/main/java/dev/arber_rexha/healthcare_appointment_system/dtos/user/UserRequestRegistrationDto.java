package dev.arber_rexha.healthcare_appointment_system.dtos.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestRegistrationDto {

    @NotBlank(message = "Name is required")
    private String name;

    private String surname;

    private String phoneNumber;

    private Integer age;

    private String gender;

    @NotBlank(message = "Email is required")
    @Email(message = "Email is not valid")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    @NotBlank(message = "Confirm Password is required")
    private String confirmPassword;

    private Integer clinicId;

}
