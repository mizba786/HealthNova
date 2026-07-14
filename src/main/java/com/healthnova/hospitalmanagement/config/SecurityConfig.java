package com.healthnova.hospitalmanagement.config;

import com.healthnova.hospitalmanagement.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider();

        provider.setUserDetailsService(
                customUserDetailsService
        );

        provider.setPasswordEncoder(
                passwordEncoder()
        );

        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http

                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        // Public APIs
                        .requestMatchers(
                                "/api/auth/admin-exists",
                                "/api/auth/create-first-admin",
                                "/api/auth/login",
                                "/api/auth/forgot-password",
                                "/api/auth/verify-otp",
                                "/api/auth/reset-password",
                                "/api/auth/change-password",   // ADD
                                "/api/auth/refresh-token",
                                "/api/auth/logout",            // ADD
                                "/api/auth/send-verification-otp",
                                "/api/auth/verify-registration-otp"
                        ).permitAll()
                                .requestMatchers(HttpMethod.GET, "/api/admin/departments")
                                .hasAnyRole("SUPER_ADMIN", "RECEPTIONIST")

                                .requestMatchers(HttpMethod.GET, "/api/admin/doctors")
                                .hasAnyRole("SUPER_ADMIN", "RECEPTIONIST")
                        // Admin APIs
                        .requestMatchers("/api/admin/**")
                        .hasRole("SUPER_ADMIN")

                        // Doctor APIs
                        .requestMatchers("/api/doctors/**")
                        .hasRole("DOCTOR")

                        // Receptionist APIs
                        .requestMatchers("/api/receptionists/**")
                        .hasRole("RECEPTIONIST")
// Appointment APIs for Receptionist

                                .requestMatchers(HttpMethod.GET,
                                        "/api/appointments/**")
                                .hasAnyRole("RECEPTIONIST", "DOCTOR")

                                .requestMatchers(HttpMethod.POST,
                                        "/api/appointments/book")
                                .hasRole("RECEPTIONIST")

                                .requestMatchers(HttpMethod.PUT,
                                        "/api/appointments/cancel/**")
                                .hasRole("RECEPTIONIST")
                        // Lab APIs
                        .requestMatchers("/api/lab-technicians/**")
                        .hasRole("LAB_TECHNICIAN")
                                .requestMatchers(HttpMethod.GET,
                                        "/api/lab-requests/pending")
                                .hasRole("LAB_TECHNICIAN")

                                .requestMatchers(HttpMethod.PUT,
                                        "/api/lab-requests/*/accept")
                                .hasRole("LAB_TECHNICIAN")

                                .requestMatchers(HttpMethod.GET,
                                        "/api/lab-requests/*")
                                .hasRole("LAB_TECHNICIAN")

                                .requestMatchers(HttpMethod.POST,
                                        "/api/lab-reports")
                                .hasRole("LAB_TECHNICIAN")

                                .requestMatchers(HttpMethod.GET,
                                        "/api/lab-reports/**")
                                .hasRole("LAB_TECHNICIAN")
                        .requestMatchers(HttpMethod.POST,
                                "/api/prescriptions")
                        .hasRole("DOCTOR")

                        .requestMatchers(HttpMethod.POST,
                                "/api/prescriptions/add-medicine")
                        .hasRole("DOCTOR")

                        .requestMatchers(HttpMethod.PUT,
                                "/api/prescriptions/dispense/**")
                        .hasRole("PHARMACIST")

                        .requestMatchers(HttpMethod.GET,
                                "/api/prescriptions/**")
                        .hasAnyRole("DOCTOR","PHARMACIST")
                        .requestMatchers(HttpMethod.GET,
                                "/api/medicines/**")
                        .hasAnyRole("SUPER_ADMIN","DOCTOR", "PHARMACIST")
                        // Billing APIs

                        .requestMatchers("/api/billing/**")
                        .hasRole("BILLING_STAFF")

                        .anyRequest().authenticated()

                )

                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class
                )

                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

}