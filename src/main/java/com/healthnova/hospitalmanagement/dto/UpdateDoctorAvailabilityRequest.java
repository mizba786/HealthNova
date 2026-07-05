package com.healthnova.hospitalmanagement.dto;

public class UpdateDoctorAvailabilityRequest {

    private String availability;

    public UpdateDoctorAvailabilityRequest() {
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }
}