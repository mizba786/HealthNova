package com.healthnova.hospitalmanagement.dto;

public class CreateLabRequestRequest {

    private String appointmentId;
    private String labTestId;
    private String priority;

    public CreateLabRequestRequest() {
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getLabTestId() {
        return labTestId;
    }

    public void setLabTestId(String labTestId) {
        this.labTestId = labTestId;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}