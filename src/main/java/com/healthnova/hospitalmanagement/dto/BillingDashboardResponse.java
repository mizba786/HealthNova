package com.healthnova.hospitalmanagement.dto;

public class BillingDashboardResponse {

    private long totalBills;

    private long todayBills;

    private double totalRevenue;

    private double todayRevenue;

    private long paidBills;

    private long pendingPayments;

    public BillingDashboardResponse() {
    }

    public long getTotalBills() {
        return totalBills;
    }

    public void setTotalBills(long totalBills) {
        this.totalBills = totalBills;
    }

    public long getTodayBills() {
        return todayBills;
    }

    public void setTodayBills(long todayBills) {
        this.todayBills = todayBills;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public double getTodayRevenue() {
        return todayRevenue;
    }

    public void setTodayRevenue(double todayRevenue) {
        this.todayRevenue = todayRevenue;
    }

    public long getPaidBills() {
        return paidBills;
    }

    public void setPaidBills(long paidBills) {
        this.paidBills = paidBills;
    }

    public long getPendingPayments() {
        return pendingPayments;
    }

    public void setPendingPayments(long pendingPayments) {
        this.pendingPayments = pendingPayments;
    }
}