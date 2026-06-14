package com.healthnova.hospitalmanagement.dto;

public class PrescriptionDashboardResponse {

    private long totalPrescriptions;
    private long todayPrescriptions;

    public long getTotalPrescriptions() {
        return totalPrescriptions;
    }

    public void setTotalPrescriptions(long totalPrescriptions) {
        this.totalPrescriptions = totalPrescriptions;
    }

    public long getTodayPrescriptions() {
        return todayPrescriptions;
    }

    public void setTodayPrescriptions(long todayPrescriptions) {
        this.todayPrescriptions = todayPrescriptions;
    }
}