package com.healthnova.hospitalmanagement.dto;
import com.healthnova.hospitalmanagement.entity.Patient;
import java.util.List;
public class ReceptionistDashboardResponse {
    private long completedAppointments;

    private long cancelledAppointments;
    private long totalPatients;
    private long malePatients;
    private long femalePatients;
    private long newPatientsToday;
    private List<Patient> recentRegistrations;
    private long todayAppointments;
    private long upcomingAppointments;
    private long pendingBills;

    public ReceptionistDashboardResponse() {
    }

    public ReceptionistDashboardResponse(
            long totalPatients,
            long malePatients,
            long femalePatients,
            long newPatientsToday,
            long todayAppointments,
            long upcomingAppointments,
            long completedAppointments,
            long cancelledAppointments,
            long pendingBills,
            List<Patient> recentRegistrations) {

        this.totalPatients = totalPatients;
        this.malePatients = malePatients;
        this.femalePatients = femalePatients;
        this.newPatientsToday = newPatientsToday;
        this.todayAppointments = todayAppointments;
        this.upcomingAppointments = upcomingAppointments;
        this.completedAppointments = completedAppointments;
        this.cancelledAppointments = cancelledAppointments;
        this.pendingBills = pendingBills;
        this.recentRegistrations = recentRegistrations;
    }

    public long getTotalPatients() {
        return totalPatients;
    }

    public void setTotalPatients(long totalPatients) {
        this.totalPatients = totalPatients;
    }

    public long getMalePatients() {
        return malePatients;
    }

    public void setMalePatients(long malePatients) {
        this.malePatients = malePatients;
    }

    public long getFemalePatients() {
        return femalePatients;
    }

    public void setFemalePatients(long femalePatients) {
        this.femalePatients = femalePatients;
    }

    public long getNewPatientsToday() {
        return newPatientsToday;
    }

    public void setNewPatientsToday(long newPatientsToday) {
        this.newPatientsToday = newPatientsToday;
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

    public long getPendingBills() {
        return pendingBills;
    }

    public void setPendingBills(long pendingBills) {
        this.pendingBills = pendingBills;
    }

    public List<Patient> getRecentRegistrations() {
        return recentRegistrations;
    }

    public void setRecentRegistrations(
            List<Patient> recentRegistrations) {
        this.recentRegistrations = recentRegistrations;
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
}