package com.healthnova.hospitalmanagement.controller;
import com.healthnova.hospitalmanagement.dto.ForgotPasswordRequest;
import com.healthnova.hospitalmanagement.dto.AuthResponse;
import com.healthnova.hospitalmanagement.dto.LoginRequest;
import com.healthnova.hospitalmanagement.entity.User;
import com.healthnova.hospitalmanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.healthnova.hospitalmanagement.dto.VerifyOtpRequest;
import com.healthnova.hospitalmanagement.dto.ChangePasswordRequest;
import com.healthnova.hospitalmanagement.dto.ResetPasswordRequest;
import com.healthnova.hospitalmanagement.dto.RefreshTokenRequest;
@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;

    // Check Super Admin Exists
    @GetMapping("/admin-exists")
    public ResponseEntity<?> adminExists() {

        return ResponseEntity.ok(
                userService.adminExists()
        );
    }

    // Create First Super Admin
    @PostMapping("/create-first-admin")
    public ResponseEntity<?> createFirstAdmin(
            @RequestBody User user) {

        try {

            return ResponseEntity.ok(
                    userService.createFirstAdmin(user)
            );

        } catch (Exception e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request) {

        try {

            AuthResponse response =
                    userService.login(
                            request.getEmail(),
                            request.getPassword()
                    );

            return ResponseEntity.ok(response);

        } catch (Exception e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }
    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(
            @RequestBody ForgotPasswordRequest request) {

        try {

            return ResponseEntity.ok(
                    userService.forgotPassword(
                            request.getEmail()
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(
            @RequestBody VerifyOtpRequest request) {

        try {

            return ResponseEntity.ok(
                    userService.verifyOtp(
                            request.getEmail(),
                            request.getOtp()
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(
            @RequestBody ResetPasswordRequest request) {

        try {

            return ResponseEntity.ok(
                    userService.resetPassword(
                            request.getEmail(),
                            request.getNewPassword()
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PutMapping("/change-password")
    public ResponseEntity<?> changePassword(
            @RequestBody ChangePasswordRequest request) {

        try {

            return ResponseEntity.ok(
                    userService.changePassword(
                            request.getEmail(),
                            request.getOldPassword(),
                            request.getNewPassword()
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PostMapping("/refresh-token")
    public ResponseEntity<?> refreshToken(
            @RequestBody RefreshTokenRequest request) {

        try {

            return ResponseEntity.ok(
                    userService.refreshToken(
                            request.getRefreshToken()
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PostMapping("/logout")
    public ResponseEntity<?> logout() {

        return ResponseEntity.ok("Logged Out Successfully");
    }
}