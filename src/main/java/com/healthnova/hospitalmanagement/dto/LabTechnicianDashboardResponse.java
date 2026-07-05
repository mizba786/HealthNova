package com.healthnova.hospitalmanagement.dto;

public class LabTechnicianDashboardResponse {

    private long pendingRequests;

    private long inProgressTests;

    private long completedReports;

    private long todayReports;

    private long totalReportsUploaded;

    public LabTechnicianDashboardResponse() {
    }

    public LabTechnicianDashboardResponse(long pendingRequests,
                                          long inProgressTests,
                                          long completedReports,
                                          long todayReports,
                                          long totalReportsUploaded) {
        this.pendingRequests = pendingRequests;
        this.inProgressTests = inProgressTests;
        this.completedReports = completedReports;
        this.todayReports = todayReports;
        this.totalReportsUploaded = totalReportsUploaded;
    }

    public long getPendingRequests() {
        return pendingRequests;
    }

    public void setPendingRequests(long pendingRequests) {
        this.pendingRequests = pendingRequests;
    }

    public long getInProgressTests() {
        return inProgressTests;
    }

    public void setInProgressTests(long inProgressTests) {
        this.inProgressTests = inProgressTests;
    }

    public long getCompletedReports() {
        return completedReports;
    }

    public void setCompletedReports(long completedReports) {
        this.completedReports = completedReports;
    }

    public long getTodayReports() {
        return todayReports;
    }

    public void setTodayReports(long todayReports) {
        this.todayReports = todayReports;
    }

    public long getTotalReportsUploaded() {
        return totalReportsUploaded;
    }

    public void setTotalReportsUploaded(long totalReportsUploaded) {
        this.totalReportsUploaded = totalReportsUploaded;
    }
}