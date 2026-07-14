package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.entity.Medicine;
import com.healthnova.hospitalmanagement.service.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/medicines")
@CrossOrigin("*")
public class MedicineController {

    @Autowired
    private MedicineService medicineService;

    // Add Medicine
    @PostMapping
    public ResponseEntity<?> addMedicine(
            @RequestBody Medicine medicine) {

        return ResponseEntity.ok(
                medicineService.addMedicine(medicine)
        );
    }

    // View All Medicines
    @GetMapping
    public ResponseEntity<?> getAllMedicines() {

        return ResponseEntity.ok(
                medicineService.getAllMedicines()
        );
    }

    // View Single Medicine
    @GetMapping("/{medicineId}")
    public ResponseEntity<?> getMedicine(
            @PathVariable String medicineId) {

        return ResponseEntity.ok(
                medicineService.getMedicine(
                        medicineId
                )
        );
    }

    // Update Medicine
    @PutMapping("/{medicineId}")
    public ResponseEntity<?> updateMedicine(
            @PathVariable String medicineId,
            @RequestBody Medicine medicine) {

        return ResponseEntity.ok(
                medicineService.updateMedicine(
                        medicineId,
                        medicine
                )
        );
    }

    // Search Medicine
    @GetMapping("/search/{medicineName}")
    public ResponseEntity<?> searchMedicine(
            @PathVariable String medicineName) {

        return ResponseEntity.ok(
                medicineService.searchMedicine(
                        medicineName
                )
        );
    }

    // Low Stock Medicines
    @GetMapping("/low-stock")
    public ResponseEntity<?> lowStockMedicines() {

        return ResponseEntity.ok(
                medicineService.getLowStockMedicines()
        );
    }

}