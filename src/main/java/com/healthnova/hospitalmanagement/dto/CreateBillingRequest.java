package com.healthnova.hospitalmanagement.dto;

public class CreateBillingRequest {

    private String appointmentId;

    private String paymentMethod;

    public CreateBillingRequest() {
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}