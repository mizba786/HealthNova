package com.healthnova.hospitalmanagement.dto;

public class AdminDashboardResponse {

    private long totalDoctors;

    private long totalReceptionists;

    private long totalLabTechnicians;

    private long totalPharmacists;

    private long totalBillingStaff;

    private long totalPatients;

    private long todayAppointments;

    private double todayRevenue;

    private long pendingLabRequests;

    private long lowStockMedicines;

    public AdminDashboardResponse() {
    }

    public long getTotalDoctors() {
        return totalDoctors;
    }

    public void setTotalDoctors(long totalDoctors) {
        this.totalDoctors = totalDoctors;
    }

    public long getTotalReceptionists() {
        return totalReceptionists;
    }

    public void setTotalReceptionists(long totalReceptionists) {
        this.totalReceptionists = totalReceptionists;
    }

    public long getTotalLabTechnicians() {
        return totalLabTechnicians;
    }

    public void setTotalLabTechnicians(long totalLabTechnicians) {
        this.totalLabTechnicians = totalLabTechnicians;
    }

    public long getTotalPharmacists() {
        return totalPharmacists;
    }

    public void setTotalPharmacists(long totalPharmacists) {
        this.totalPharmacists = totalPharmacists;
    }

    public long getTotalBillingStaff() {
        return totalBillingStaff;
    }

    public void setTotalBillingStaff(long totalBillingStaff) {
        this.totalBillingStaff = totalBillingStaff;
    }

    public long getTotalPatients() {
        return totalPatients;
    }

    public void setTotalPatients(long totalPatients) {
        this.totalPatients = totalPatients;
    }

    public long getTodayAppointments() {
        return todayAppointments;
    }

    public void setTodayAppointments(long todayAppointments) {
        this.todayAppointments = todayAppointments;
    }

    public double getTodayRevenue() {
        return todayRevenue;
    }

    public void setTodayRevenue(double todayRevenue) {
        this.todayRevenue = todayRevenue;
    }

    public long getPendingLabRequests() {
        return pendingLabRequests;
    }

    public void setPendingLabRequests(long pendingLabRequests) {
        this.pendingLabRequests = pendingLabRequests;
    }

    public long getLowStockMedicines() {
        return lowStockMedicines;
    }

    public void setLowStockMedicines(long lowStockMedicines) {
        this.lowStockMedicines = lowStockMedicines;
    }
}