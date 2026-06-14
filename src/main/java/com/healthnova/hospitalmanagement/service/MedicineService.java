package com.healthnova.hospitalmanagement.service;
import com.healthnova.hospitalmanagement.dto.PharmacyDashboardResponse;
import com.healthnova.hospitalmanagement.entity.Medicine;
import com.healthnova.hospitalmanagement.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MedicineService {

    @Autowired
    private MedicineRepository medicineRepository;

    public Medicine saveMedicine(Medicine medicine) {
        return medicineRepository.save(medicine);
    }

    public List<Medicine> getAllMedicines() {
        return medicineRepository.findAll();
    }

    public Medicine getMedicineById(Long id) {
        return medicineRepository.findById(id).orElse(null);
    }

    public Medicine updateMedicine(Long id, Medicine medicine) {

        Medicine existingMedicine =
                medicineRepository.findById(id).orElse(null);

        if (existingMedicine == null) {
            return null;
        }

        existingMedicine.setMedicineId(medicine.getMedicineId());
        existingMedicine.setMedicineName(medicine.getMedicineName());
        existingMedicine.setCategory(medicine.getCategory());
        existingMedicine.setQuantity(medicine.getQuantity());
        existingMedicine.setPrice(medicine.getPrice());
        existingMedicine.setExpiryDate(medicine.getExpiryDate());

        return medicineRepository.save(existingMedicine);
    }

    public void deleteMedicine(Long id) {
        medicineRepository.deleteById(id);
    }

    public List<Medicine> searchByMedicineName(String medicineName) {
        return medicineRepository
                .findByMedicineNameContainingIgnoreCase(medicineName);
    }

    public long getAvailableStockCount() {
        return medicineRepository.countByQuantityGreaterThan(0);
    }

    public long getLowStockCount() {
        return medicineRepository.countByQuantityLessThanEqual(10);
    }

    public long getExpiredMedicinesCount() {
        return medicineRepository
                .countByExpiryDateBefore(LocalDate.now());
    }

    public long getTotalMedicinesCount() {
        return medicineRepository.count();
    }

    public PharmacyDashboardResponse getDashboardData() {

        PharmacyDashboardResponse response =
                new PharmacyDashboardResponse();

        response.setTotalMedicines(
                medicineRepository.count());

        response.setAvailableStock(
                medicineRepository.countByQuantityGreaterThan(0));

        response.setLowStockMedicines(
                medicineRepository.countByQuantityLessThanEqual(10));

        response.setExpiredMedicines(
                medicineRepository.countByExpiryDateBefore(
                        LocalDate.now()));

        return response;
    }
}