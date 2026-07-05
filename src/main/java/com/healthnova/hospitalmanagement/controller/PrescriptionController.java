package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.entity.Prescription;
import com.healthnova.hospitalmanagement.entity.PrescriptionItem;
import com.healthnova.hospitalmanagement.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.healthnova.hospitalmanagement.dto.CreatePrescriptionRequest;
import com.healthnova.hospitalmanagement.dto.AddMedicineRequest;
@RestController
@RequestMapping("/api/prescriptions")
@CrossOrigin("*")
public class PrescriptionController {

    @Autowired
    private PrescriptionService prescriptionService;

    // Doctor Creates Prescription
    @PostMapping
    public ResponseEntity<?> createPrescription(
            @RequestBody CreatePrescriptionRequest request) {

        try {

            return ResponseEntity.ok(
                    prescriptionService.createPrescription(
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // Add Medicine To Prescription
    @PostMapping("/add-medicine")
    public ResponseEntity<?> addMedicine(
            @RequestBody AddMedicineRequest request) {

        return ResponseEntity.ok(
                prescriptionService.addMedicine(
                        request
                )
        );
    }

    // View All Prescriptions
    @GetMapping
    public ResponseEntity<?> getAllPrescriptions() {

        return ResponseEntity.ok(
                prescriptionService.getAllPrescriptions()
        );
    }

    // View Single Prescription
    @GetMapping("/{prescriptionId}")
    public ResponseEntity<?> getPrescription(
            @PathVariable String prescriptionId) {

        return ResponseEntity.ok(
                prescriptionService.getPrescription(
                        prescriptionId
                )
        );
    }

    // View Medicines Of Prescription
    @GetMapping("/{prescriptionId}/items")
    public ResponseEntity<?> getPrescriptionItems(
            @PathVariable String prescriptionId) {

        return ResponseEntity.ok(
                prescriptionService.getPrescriptionItems(
                        prescriptionId
                )
        );
    }

    // Pending Prescriptions
    @GetMapping("/pending")
    public ResponseEntity<?> getPendingPrescriptions() {

        return ResponseEntity.ok(
                prescriptionService.getPendingPrescriptions()
        );
    }

    // Dispense Prescription
    @PutMapping("/dispense/{prescriptionId}")
    public ResponseEntity<?> dispensePrescription(
            @PathVariable String prescriptionId) {

        return ResponseEntity.ok(
                prescriptionService.dispensePrescription(
                        prescriptionId
                )
        );
    }
    // Dispensed Prescriptions
    @GetMapping("/dispensed")
    public ResponseEntity<?> getDispensedPrescriptions() {

        return ResponseEntity.ok(
                prescriptionService.getDispensedPrescriptions()
        );
    }
    // My Dispensed Prescriptions
    @GetMapping("/my-dispensed")
    public ResponseEntity<?> getMyDispensedPrescriptions() {

        return ResponseEntity.ok(
                prescriptionService.getMyDispensedPrescriptions()
        );
    }
    // Pharmacy Dashboard
    @GetMapping("/dashboard")
    public ResponseEntity<?> dashboard() {

        return ResponseEntity.ok(
                prescriptionService.getDashboard()
        );
    }
    @GetMapping("/my-statistics")
    public ResponseEntity<?> myStatistics() {

        return ResponseEntity.ok(
                prescriptionService.getMyStatistics()
        );
    }
}