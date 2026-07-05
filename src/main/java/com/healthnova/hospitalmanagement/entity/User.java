package com.healthnova.hospitalmanagement.entity;
import com.healthnova.hospitalmanagement.dto.VerifyOtpRequest;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid format email")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Phone Number is required")
    @Column(unique = true)
    private String phoneNumber;
    @NotBlank(message = "Password is Required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    private String role;

    private boolean verified;

    private boolean active;

    private String registrationOtp;

    private String resetOtp;

    private LocalDateTime otpExpiry;

    private LocalDateTime registeredAt;

    public User() {
    }

    @PrePersist
    public void prePersist() {
        this.registeredAt = LocalDateTime.now();
        this.active = true;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getRegistrationOtp() {
        return registrationOtp;
    }

    public void setRegistrationOtp(String registrationOtp) {
        this.registrationOtp = registrationOtp;
    }

    public String getResetOtp() {
        return resetOtp;
    }

    public void setResetOtp(String resetOtp) {
        this.resetOtp = resetOtp;
    }

    public LocalDateTime getOtpExpiry() {
        return otpExpiry;
    }

    public void setOtpExpiry(LocalDateTime otpExpiry) {
        this.otpExpiry = otpExpiry;
    }

    public LocalDateTime getRegisteredAt() {
        return registeredAt;
    }
    public void setId(Long id) {
        this.id = id;
    }
    
}