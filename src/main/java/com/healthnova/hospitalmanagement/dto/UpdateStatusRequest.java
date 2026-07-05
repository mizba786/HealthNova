package com.healthnova.hospitalmanagement.dto;

public class UpdateStatusRequest {

    private boolean active;

    public UpdateStatusRequest() {
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}