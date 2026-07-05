package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.dto.BillingResponse;
import com.healthnova.hospitalmanagement.dto.CreateBillRequest;
import com.healthnova.hospitalmanagement.entity.Billing;
import com.healthnova.hospitalmanagement.service.BillingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/billing")
@CrossOrigin("*")
public class BillingController {

    @Autowired
    private BillingService billingService;

    // Generate Bill
    @PostMapping
    public ResponseEntity<?> generateBill(
            @RequestBody CreateBillRequest request) {

        try {

            BillingResponse response =
                    billingService.generateBill(
                            request
                    );

            return ResponseEntity.ok(
                    response
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // View All Bills
    @GetMapping
    public ResponseEntity<?> getAllBills() {

        return ResponseEntity.ok(
                billingService.getAllBills()
        );
    }

    // View Single Bill
    @GetMapping("/{billId}")
    public ResponseEntity<?> getBill(
            @PathVariable String billId) {

        return ResponseEntity.ok(
                billingService.getBill(
                        billId
                )
        );
    }

    // Patient Bill History
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<?> getPatientBills(
            @PathVariable String patientId) {

        return ResponseEntity.ok(
                billingService.getPatientBills(
                        patientId
                )
        );
    }
    @GetMapping("/dashboard")
    public ResponseEntity<?> dashboard() {

        return ResponseEntity.ok(
                billingService.getDashboard()
        );
    }
}