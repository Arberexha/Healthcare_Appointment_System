package dev.arber_rexha.healthcare_appointment_system.dtos.auth;
import lombok.Data;

@Data
public class ResetPasswordRequest {
    private String username;
    private String newPassword;
}
