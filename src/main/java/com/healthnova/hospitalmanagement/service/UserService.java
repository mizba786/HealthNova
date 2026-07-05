package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.config.JwtUtil;
import com.healthnova.hospitalmanagement.dto.AuthResponse;
import com.healthnova.hospitalmanagement.entity.User;
import com.healthnova.hospitalmanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private EmailService emailService;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // Check if Super Admin already exists
    public boolean adminExists() {

        return userRepository.existsByRole("SUPER_ADMIN");
    }

    // Create First Super Admin
    public String createFirstAdmin(User user) {

        if (userRepository.existsByRole("SUPER_ADMIN")) {
            throw new RuntimeException("Super Admin Already Exists");
        }

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email Already Exists");
        }

        user.setRole("SUPER_ADMIN");

        user.setVerified(true);

        user.setActive(true);

        user.setPassword(
                passwordEncoder.encode(
                        user.getPassword()
                )
        );

        userRepository.save(user);

        return "Super Admin Created Successfully";
    }

    // Login
    public AuthResponse login(
            String email,
            String password) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new RuntimeException("Invalid Email");
        }

        if (!user.isActive()) {
            throw new RuntimeException("Account is Deactivated");
        }

        if (!user.isVerified()) {
            throw new RuntimeException("Please Verify Your Email");
        }

        if (!passwordEncoder.matches(
                password,
                user.getPassword())) {

            throw new RuntimeException("Invalid Password");
        }

        String accessToken =
                jwtUtil.generateAccessToken(
                        user.getEmail(),
                        user.getRole()
                );

        String refreshToken =
                jwtUtil.generateRefreshToken(
                        user.getEmail()
                );

        return new AuthResponse(
                user.getId(),
                accessToken,
                refreshToken,
                user.getRole(),
                user.getName(),
                user.getEmail()
        );
    }

    // Refresh Token
    public AuthResponse refreshToken(
            String refreshToken) {

        if (!jwtUtil.validateToken(refreshToken)) {
            throw new RuntimeException("Invalid Refresh Token");
        }

        String email = jwtUtil.extractEmail(refreshToken);

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new RuntimeException("User Not Found");
        }

        String accessToken =
                jwtUtil.generateAccessToken(
                        user.getEmail(),
                        user.getRole()
                );

        return new AuthResponse(
                user.getId(),
                accessToken,
                refreshToken,
                user.getRole(),
                user.getName(),
                user.getEmail()
        );
    }

    // Get User By Email
    public User getUserByEmail(
            String email) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new RuntimeException("User Not Found");
        }

        return user;
    }

    // Get Logged In User
    public User getLoggedInUser() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String email = authentication.getName();

        return getUserByEmail(email);
    }
    private String generateOtp() {

        return String.valueOf(
                (int) (Math.random() * 900000) + 100000
        );
    }
    public String forgotPassword(String email) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new RuntimeException("User Not Found");
        }

        String otp = generateOtp();

        user.setResetOtp(otp);

        user.setOtpExpiry(
                java.time.LocalDateTime.now().plusMinutes(5)
        );

        userRepository.save(user);

        emailService.sendEmail(
                user.getEmail(),
                "HealthNova Password Reset OTP",
                "Dear " + user.getName() +
                        ",\n\nYour OTP for password reset is: " +
                        otp +
                        "\n\nThis OTP is valid for 5 minutes."
        );

        return "OTP Sent Successfully";
    }
    public String verifyOtp(
            String email,
            String otp) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new RuntimeException("User Not Found");
        }

        if (user.getResetOtp() == null) {
            throw new RuntimeException("Please Request OTP First");
        }

        if (!user.getResetOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }

        if (user.getOtpExpiry().isBefore(java.time.LocalDateTime.now())) {
            throw new RuntimeException("OTP Expired");
        }

        return "OTP Verified Successfully";
    }
    public String resetPassword(
            String email,
            String newPassword) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new RuntimeException("User Not Found");
        }

        user.setPassword(
                passwordEncoder.encode(newPassword)
        );

        user.setResetOtp(null);

        user.setOtpExpiry(null);

        userRepository.save(user);

        return "Password Reset Successfully";
    }
    public String changePassword(
            String email,
            String oldPassword,
            String newPassword) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new RuntimeException("User Not Found");
        }

        if (!passwordEncoder.matches(
                oldPassword,
                user.getPassword())) {

            throw new RuntimeException("Old Password is Incorrect");
        }

        user.setPassword(
                passwordEncoder.encode(newPassword)
        );

        userRepository.save(user);

        return "Password Changed Successfully";
    }
}