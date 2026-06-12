package com.healthnova.hospitalmanagement.controller;
import com.healthnova.hospitalmanagement.dto.AuthResponse;
import com.healthnova.hospitalmanagement.entity.User;
import com.healthnova.hospitalmanagement.service.UserService;
import com.healthnova.hospitalmanagement.dto.RefreshTokenRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.healthnova.hospitalmanagement.dto.ChangePasswordRequest;

import java.util.Map;
@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;

    // REGISTER USER
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(
            @Valid @RequestBody User user) {

        try {
            return ResponseEntity.ok(
                    userService.registerUser(user)
            );
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // LOGIN USER
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody User user) {

        try {
            AuthResponse response =
                    userService.loginAndGenerateToken(
                            user.getEmail(),
                            user.getPhoneNumber(),
                            user.getPassword()
                    );

            return ResponseEntity.ok(response);


        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // FORGOT PASSWORD
    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(
            @RequestParam String email) {

        try {

            return ResponseEntity.ok(
                    userService.forgotPassword(email)
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(
            @RequestBody Map<String, String> data) {

        try {

            return ResponseEntity.ok(
                    userService.verifyOtp(
                            data.get("email"),
                            data.get("otp")
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    // GET ALL USERS
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(
            @RequestBody Map<String, String> data) {

        try {

            return ResponseEntity.ok(
                    userService.resetPassword(
                            data.get("email"),
                            data.get("newPassword")
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @GetMapping("/admin-exists")
    public ResponseEntity<?> adminExists() {

        return ResponseEntity.ok(
                userService.adminExists()
        );
    }
    @PostMapping("/create-first-admin")
    public ResponseEntity<?> createFirstAdmin(
            @RequestBody User user) {

        try {

            return ResponseEntity.ok(
                    userService.createFirstAdmin(user)
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @GetMapping
    public ResponseEntity<?> getAllUsers() {

        return ResponseEntity.ok(
                userService.getAllUsers()
        );
    }

    // UPDATE USER
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(
            @PathVariable Long id,
            @RequestBody User user) {

        return ResponseEntity.ok(
                userService.updateUser(id, user)
        );
    }


    // DELETE USER
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(
            @PathVariable Long id) {

        userService.deleteUser(id);

        return ResponseEntity.ok(
                "User Deleted Successfully"
        );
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
    @PostMapping("/logout")
    public ResponseEntity<?> logout() {

        return ResponseEntity.ok(
                "Logged Out Successfully"
        );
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

    @PostMapping("/send-verification-otp")
    public ResponseEntity<?> sendVerificationOtp(
            @RequestParam String email) {

        try {

            return ResponseEntity.ok(
                    userService.sendVerificationOtp(email)
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PostMapping("/verify-registration-otp")
    public ResponseEntity<?> verifyRegistrationOtp(
            @RequestBody Map<String, String> data) {

        try {

            return ResponseEntity.ok(
                    userService.verifyRegistrationOtp(
                            data.get("email"),
                            data.get("otp")
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
}