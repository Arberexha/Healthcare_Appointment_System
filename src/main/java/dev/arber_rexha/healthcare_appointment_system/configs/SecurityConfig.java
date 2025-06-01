package dev.arber_rexha.healthcare_appointment_system.configs;

import dev.arber_rexha.healthcare_appointment_system.entities.User;
import dev.arber_rexha.healthcare_appointment_system.repositories.UserRepository;
import dev.arber_rexha.healthcare_appointment_system.security.AppUserDetailsService;
import dev.arber_rexha.healthcare_appointment_system.security.JwtAuthenticationFilter;
import dev.arber_rexha.healthcare_appointment_system.services.AuthenticationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static dev.arber_rexha.healthcare_appointment_system.entities.Permission.*;
import static dev.arber_rexha.healthcare_appointment_system.entities.Role.*;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter(AuthenticationService authenticationService) {
        return new JwtAuthenticationFilter(authenticationService);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
                                                   JwtAuthenticationFilter jwtAuthenticationFilter) throws Exception {
        http.authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/v1/auth/**").permitAll()

                        .requestMatchers(HttpMethod.GET, "/api/v1/doctors/**")
                        .hasAnyRole(ADMIN.name(), DOCTOR.name(), RECEPTIONIST.name(),PATIENT.name())
                        .requestMatchers(HttpMethod.POST, "/api/v1/doctors/**")
                        .hasAnyRole(ADMIN.name(), RECEPTIONIST.name()) //

                        .requestMatchers("/api/v1/appointments/**")
                        .hasAnyRole(ADMIN.name(), DOCTOR.name(), PATIENT.name(), RECEPTIONIST.name())

                        .requestMatchers("/api/v1/patients/**")
                        .hasAnyRole(ADMIN.name(), DOCTOR.name(), RECEPTIONIST.name())
                        .requestMatchers(HttpMethod.GET, "/api/v1/patients/**")
                        .hasAnyAuthority(PATIENT_READ.name(), DOCTOR_READ.name())
                        .requestMatchers(HttpMethod.POST, "/api/v1/patients/**")
                        .hasAnyAuthority(PATIENT_WRITE.name(), DOCTOR_WRITE.name())

                        .anyRequest().authenticated()
                )
                .csrf(csrf -> csrf.disable())
                .cors(cors -> {}) // Enable CORS
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService(UserRepository userRepository) {
        AppUserDetailsService appUserDetailsService = new AppUserDetailsService(userRepository);

        String email = "admin@healthcare.com";
        userRepository.findByEmail(email).orElseGet(() -> {
            var user = User.builder()
                    .fullName("Admin User")
                    .email(email)
                    .role(ADMIN)
                    .password(passwordEncoder().encode("password"))
                    .build();
            return userRepository.save(user);
        });

        return appUserDetailsService;
    }
}
