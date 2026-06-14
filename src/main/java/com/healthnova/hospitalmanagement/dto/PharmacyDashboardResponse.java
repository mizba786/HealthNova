package com.healthnova.hospitalmanagement.dto;

public class PharmacyDashboardResponse {

    private long totalMedicines;
    private long availableStock;
    private long lowStockMedicines;
    private long expiredMedicines;

    public long getTotalMedicines() {
        return totalMedicines;
    }

    public void setTotalMedicines(long totalMedicines) {
        this.totalMedicines = totalMedicines;
    }

    public long getAvailableStock() {
        return availableStock;
    }

    public void setAvailableStock(long availableStock) {
        this.availableStock = availableStock;
    }

    public long getLowStockMedicines() {
        return lowStockMedicines;
    }

    public void setLowStockMedicines(long lowStockMedicines) {
        this.lowStockMedicines = lowStockMedicines;
    }

    public long getExpiredMedicines() {
        return expiredMedicines;
    }

    public void setExpiredMedicines(long expiredMedicines) {
        this.expiredMedicines = expiredMedicines;
    }
}