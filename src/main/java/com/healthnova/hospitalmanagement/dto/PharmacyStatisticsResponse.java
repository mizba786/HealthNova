package com.healthnova.hospitalmanagement.dto;

public class PharmacyStatisticsResponse {

    private long myDispensedPrescriptions;

    private long pendingPrescriptions;

    private long totalMedicines;

    private long lowStockMedicines;

    public PharmacyStatisticsResponse() {
    }

    public long getMyDispensedPrescriptions() {
        return myDispensedPrescriptions;
    }

    public void setMyDispensedPrescriptions(long myDispensedPrescriptions) {
        this.myDispensedPrescriptions = myDispensedPrescriptions;
    }

    public long getPendingPrescriptions() {
        return pendingPrescriptions;
    }

    public void setPendingPrescriptions(long pendingPrescriptions) {
        this.pendingPrescriptions = pendingPrescriptions;
    }

    public long getTotalMedicines() {
        return totalMedicines;
    }

    public void setTotalMedicines(long totalMedicines) {
        this.totalMedicines = totalMedicines;
    }

    public long getLowStockMedicines() {
        return lowStockMedicines;
    }

    public void setLowStockMedicines(long lowStockMedicines) {
        this.lowStockMedicines = lowStockMedicines;
    }
}