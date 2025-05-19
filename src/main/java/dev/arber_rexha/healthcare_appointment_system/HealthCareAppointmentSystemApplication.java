package dev.arber_rexha.healthcare_appointment_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@SpringBootApplication
@EnableMethodSecurity
public class HealthCareAppointmentSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(HealthCareAppointmentSystemApplication.class, args);
    }

}
