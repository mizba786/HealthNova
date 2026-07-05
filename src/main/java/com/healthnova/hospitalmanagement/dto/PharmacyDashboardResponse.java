package com.healthnova.hospitalmanagement.dto;

public class PharmacyDashboardResponse {

    private long totalMedicines;

    private long availableMedicines;

    private long outOfStockMedicines;

    private long lowStockMedicines;

    private long pendingPrescriptions;

    private long dispensedPrescriptions;

    public PharmacyDashboardResponse() {
    }

    public long getTotalMedicines() {
        return totalMedicines;
    }

    public void setTotalMedicines(long totalMedicines) {
        this.totalMedicines = totalMedicines;
    }

    public long getAvailableMedicines() {
        return availableMedicines;
    }

    public void setAvailableMedicines(long availableMedicines) {
        this.availableMedicines = availableMedicines;
    }

    public long getOutOfStockMedicines() {
        return outOfStockMedicines;
    }

    public void setOutOfStockMedicines(long outOfStockMedicines) {
        this.outOfStockMedicines = outOfStockMedicines;
    }

    public long getLowStockMedicines() {
        return lowStockMedicines;
    }

    public void setLowStockMedicines(long lowStockMedicines) {
        this.lowStockMedicines = lowStockMedicines;
    }

    public long getPendingPrescriptions() {
        return pendingPrescriptions;
    }

    public void setPendingPrescriptions(long pendingPrescriptions) {
        this.pendingPrescriptions = pendingPrescriptions;
    }

    public long getDispensedPrescriptions() {
        return dispensedPrescriptions;
    }

    public void setDispensedPrescriptions(long dispensedPrescriptions) {
        this.dispensedPrescriptions = dispensedPrescriptions;
    }
}