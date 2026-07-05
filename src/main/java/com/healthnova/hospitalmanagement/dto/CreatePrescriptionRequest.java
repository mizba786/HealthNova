package com.healthnova.hospitalmanagement.dto;

public class CreatePrescriptionRequest {

    private String appointmentId;

    public CreatePrescriptionRequest() {
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }
}