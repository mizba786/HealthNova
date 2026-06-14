package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.entity.Medicine;
import com.healthnova.hospitalmanagement.service.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.healthnova.hospitalmanagement.dto.PharmacyDashboardResponse;
import java.util.List;

@RestController
@RequestMapping("/api/medicines")
public class MedicineController {

    @Autowired
    private MedicineService medicineService;

    @PostMapping
    public Medicine createMedicine(
            @RequestBody Medicine medicine) {

        return medicineService.saveMedicine(medicine);
    }

    @GetMapping
    public List<Medicine> getAllMedicines() {

        return medicineService.getAllMedicines();
    }

    @GetMapping("/{id}")
    public Medicine getMedicineById(
            @PathVariable Long id) {

        return medicineService.getMedicineById(id);
    }

    @PutMapping("/{id}")
    public Medicine updateMedicine(
            @PathVariable Long id,
            @RequestBody Medicine medicine) {

        return medicineService.updateMedicine(id, medicine);
    }

    @DeleteMapping("/{id}")
    public String deleteMedicine(
            @PathVariable Long id) {

        medicineService.deleteMedicine(id);

        return "Medicine deleted successfully";
    }

    @GetMapping("/search")
    public List<Medicine> searchMedicine(
            @RequestParam String medicineName) {

        return medicineService
                .searchByMedicineName(medicineName);
    }

    @GetMapping("/available-stock")
    public long getAvailableStock() {

        return medicineService
                .getAvailableStockCount();
    }

    @GetMapping("/low-stock")
    public long getLowStock() {

        return medicineService
                .getLowStockCount();
    }

    @GetMapping("/expired")
    public long getExpiredMedicines() {

        return medicineService
                .getExpiredMedicinesCount();
    }

    @GetMapping("/total")
    public long getTotalMedicines() {

        return medicineService
                .getTotalMedicinesCount();
    }
    @GetMapping("/dashboard")
    public PharmacyDashboardResponse getDashboard() {

        return medicineService.getDashboardData();
    }
}