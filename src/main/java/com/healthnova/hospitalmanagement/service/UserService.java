package com.healthnova.hospitalmanagement.service;
import com.healthnova.hospitalmanagement.dto.AuthResponse;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;


import com.healthnova.hospitalmanagement.entity.User;
import com.healthnova.hospitalmanagement.repository.UserRepository;
import com.healthnova.hospitalmanagement.config.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmailService emailService;
    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;
    public boolean adminExists() {

        User admin = userRepository.findByRole("Admin");

        return admin != null;
    }

    // REGISTER USER
    public User registerUser(User user) {

        User existingUser =
                userRepository.findByEmail(user.getEmail());

        if (existingUser != null) {
            throw new RuntimeException("Email already exists");
        }

        user.setRegisteredAt(LocalDateTime.now());

        // Encrypt Password
        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        user.setRole("Patient");
        user.setVerified(false);

        User savedUser = userRepository.save(user);

        String message =
                "Hello " + savedUser.getName() +
                        ",\n\nYour account has been created successfully." +
                        "\nPlease verify your email to activate your account.";



        try {

            emailService.sendEmail(
                    savedUser.getEmail(),
                    "Verify Your Healthnova Account",
                    message
            );

            System.out.println("EMAIL SENT SUCCESSFULLY");

        } catch (Exception e) {

            System.out.println("EMAIL FAILED");
            e.printStackTrace();
        }

        return savedUser;
    }

    public AuthResponse loginAndGenerateToken(
            String email,
            String phoneNumber,
            String password) {

        User user = loginUser(
                email,
                phoneNumber,
                password
        );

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
                accessToken,
                refreshToken
        );
    }



    // LOGIN USER
    // LOGIN USER
    public User loginUser(String email,
                          String phoneNumber,

                          String password) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new RuntimeException("User Not Found");
        }
        if (!user.isVerified()) {
            throw new RuntimeException(
                    "Please verify your email first"
            );
        }

        if (!user.getPhoneNumber().equals(phoneNumber)) {
            throw new RuntimeException("Invalid Phone Number");
        }



        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        return user;
    }

    // PASTE HERE 👇
    public String forgotPassword(String email) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new RuntimeException("Email Not Found");
        }

        String otp = String.valueOf(
                (int) (Math.random() * 900000) + 100000
        );

        user.setResetOtp(otp);
        user.setOtpExpiry(
                LocalDateTime.now().plusMinutes(5)
        );

        userRepository.save(user);

        emailService.sendEmail(
                user.getEmail(),
                "HealthNova Password Reset OTP",
                "Your OTP is: " + otp +
                        "\nValid for 5 minutes."
        );

        return "OTP Sent Successfully";
    }

    // GET ALL USERS
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    // DELETE USER
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
    public String verifyOtp(String email, String otp) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new RuntimeException("User Not Found");
        }

        if (!user.getResetOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }

        if (user.getOtpExpiry().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP Expired");
        }

        return "OTP Verified Successfully";
    }
    public String resetPassword(String email, String newPassword) {

        User user = userRepository.findByEmail(email);

        if(user == null) {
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
    public String createFirstAdmin(User user) {

        User admin =
                userRepository.findByRole("Admin");

        if(admin != null){
            throw new RuntimeException(
                    "Admin Already Exists"
            );
        }

        user.setRole("Admin");
        user.setVerified(true);

        user.setRegisteredAt(
                LocalDateTime.now()
        );

        user.setPassword(
                passwordEncoder.encode(
                        user.getPassword()
                )
        );

        userRepository.save(user);

        return "Admin Created Successfully";
    }
    // UPDATE USER
    public User updateUser(Long id, User user) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User Not Found"));

        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        existingUser.setPhoneNumber(user.getPhoneNumber());
        existingUser.setRole(user.getRole());

        existingUser.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        return userRepository.save(existingUser);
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

            throw new RuntimeException(
                    "Old Password is Incorrect"
            );
        }

        user.setPassword(
                passwordEncoder.encode(newPassword)
        );

        userRepository.save(user);

        return "Password Changed Successfully";
    }

    public AuthResponse refreshToken(String refreshToken) {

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
                accessToken,
                refreshToken
        );
    }
    public String sendVerificationOtp(String email) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new RuntimeException("User Not Found");
        }
        if (user.isVerified()) {
            throw new RuntimeException(
                    "Email already verified"
            );
        }

        String otp = String.valueOf(
                (int)(Math.random() * 900000) + 100000
        );

        user.setRegistrationOtp(otp);

        user.setOtpExpiry(
                LocalDateTime.now().plusMinutes(5)
        );

        userRepository.save(user);

        emailService.sendEmail(
                user.getEmail(),
                "HealthNova Email Verification",
                "Your OTP is: " + otp
        );

        return "Verification OTP Sent";
    }
    public String verifyRegistrationOtp(
            String email,
            String otp) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new RuntimeException("User Not Found");
        }
        if (user.getRegistrationOtp() == null) {
            throw new RuntimeException(
                    "Please request OTP first"
            );
        }

        if (!user.getRegistrationOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }

        if (user.getOtpExpiry().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP Expired");
        }

        user.setVerified(true);
        user.setRegistrationOtp(null);
        user.setOtpExpiry(null);

        userRepository.save(user);
        String message =
                "Hello " + user.getName() +
                        ",\n\nWelcome to HealthNova." +
                        "\nYour registration has been completed successfully.";

        emailService.sendEmail(
                user.getEmail(),
                "Welcome to HealthNova",
                message
        );

        return "Email Verified Successfully";
    }
}