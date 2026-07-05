package com.healthnova.hospitalmanagement.dto;

public class AuthResponse {
    private Long userId;
    private String accessToken;

    private String refreshToken;

    private String role;

    private String name;

    private String email;

    public AuthResponse() {
    }

    public AuthResponse(
            Long userId,
            String accessToken,
            String refreshToken,
            String role,
            String name,
            String email) {

        this.userId = userId;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.role = role;
        this.name = name;
        this.email = email;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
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
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}