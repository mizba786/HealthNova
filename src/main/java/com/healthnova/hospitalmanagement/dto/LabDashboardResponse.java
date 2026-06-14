package com.healthnova.hospitalmanagement.dto;

public class LabDashboardResponse {

    private long totalTests;
    private long pendingTests;
    private long completedTests;
    private long todayTests;

    public long getTotalTests() {
        return totalTests;
    }

    public void setTotalTests(long totalTests) {
        this.totalTests = totalTests;
    }

    public long getPendingTests() {
        return pendingTests;
    }

    public void setPendingTests(long pendingTests) {
        this.pendingTests = pendingTests;
    }

    public long getCompletedTests() {
        return completedTests;
    }

    public void setCompletedTests(long completedTests) {
        this.completedTests = completedTests;
    }

    public long getTodayTests() {
        return todayTests;
    }

    public void setTodayTests(long todayTests) {
        this.todayTests = todayTests;
    }
}