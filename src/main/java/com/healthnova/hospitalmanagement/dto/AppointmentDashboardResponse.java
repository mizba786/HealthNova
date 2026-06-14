package com.healthnova.hospitalmanagement.dto;

public class AppointmentDashboardResponse {

    private long totalAppointments;
    private long pendingAppointments;
    private long confirmedAppointments;
    private long inProgressAppointments;
    private long completedAppointments;
    private long cancelledAppointments;
    private long todayAppointments;

    public AppointmentDashboardResponse() {
    }

    public long getTotalAppointments() {
        return totalAppointments;
    }

    public void setTotalAppointments(long totalAppointments) {
        this.totalAppointments = totalAppointments;
    }

    public long getPendingAppointments() {
        return pendingAppointments;
    }

    public void setPendingAppointments(long pendingAppointments) {
        this.pendingAppointments = pendingAppointments;
    }

    public long getConfirmedAppointments() {
        return confirmedAppointments;
    }

    public void setConfirmedAppointments(long confirmedAppointments) {
        this.confirmedAppointments = confirmedAppointments;
    }

    public long getInProgressAppointments() {
        return inProgressAppointments;
    }

    public void setInProgressAppointments(long inProgressAppointments) {
        this.inProgressAppointments = inProgressAppointments;
    }

    public long getCompletedAppointments() {
        return completedAppointments;
    }

    public void setCompletedAppointments(long completedAppointments) {
        this.completedAppointments = completedAppointments;
    }

    public long getCancelledAppointments() {
        return cancelledAppointments;
    }

    public void setCancelledAppointments(long cancelledAppointments) {
        this.cancelledAppointments = cancelledAppointments;
    }

    public long getTodayAppointments() {
        return todayAppointments;
    }

    public void setTodayAppointments(long todayAppointments) {
        this.todayAppointments = todayAppointments;
    }
}