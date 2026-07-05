package com.healthnova.hospitalmanagement.dto;

public class DoctorDashboardResponse {

    private long todayAppointments;
    private long upcomingAppointments;
    private long completedAppointments;
    private long cancelledAppointments;
    private long totalPatientsTreated;

    public DoctorDashboardResponse() {
    }

    public DoctorDashboardResponse(
            long todayAppointments,
            long upcomingAppointments,
            long completedAppointments,
            long cancelledAppointments,
            long totalPatientsTreated) {

        this.todayAppointments = todayAppointments;
        this.upcomingAppointments = upcomingAppointments;
        this.completedAppointments = completedAppointments;
        this.cancelledAppointments = cancelledAppointments;
        this.totalPatientsTreated = totalPatientsTreated;
    }

    public long getTodayAppointments() {
        return todayAppointments;
    }

    public void setTodayAppointments(long todayAppointments) {
        this.todayAppointments = todayAppointments;
    }

    public long getUpcomingAppointments() {
        return upcomingAppointments;
    }

    public void setUpcomingAppointments(long upcomingAppointments) {
        this.upcomingAppointments = upcomingAppointments;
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

    public long getTotalPatientsTreated() {
        return totalPatientsTreated;
    }

    public void setTotalPatientsTreated(long totalPatientsTreated) {
        this.totalPatientsTreated = totalPatientsTreated;
    }
}