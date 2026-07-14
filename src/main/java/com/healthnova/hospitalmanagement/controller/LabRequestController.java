package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.entity.LabRequest;
import com.healthnova.hospitalmanagement.service.LabRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.healthnova.hospitalmanagement.dto.CreateLabRequestRequest;
@RestController
@RequestMapping("/api/lab-requests")
@CrossOrigin("*")
public class LabRequestController {

    @Autowired
    private LabRequestService labRequestService;

    // Doctor Orders Lab Test
    @PostMapping
    public ResponseEntity<?> createLabRequest(
            @RequestBody CreateLabRequestRequest request) {

        try {

            return ResponseEntity.ok(
                    labRequestService.createLabRequest(
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // View All Lab Requests
    @GetMapping
    public ResponseEntity<?> getAllLabRequests() {

        return ResponseEntity.ok(
                labRequestService.getAllLabRequests()
        );
    }

    // View One Lab Request
    @GetMapping("/{requestId}")
    public ResponseEntity<?> getLabRequest(
            @PathVariable String requestId) {

        return ResponseEntity.ok(
                labRequestService.getLabRequest(
                        requestId
                )
        );
    }

    // Doctor's Lab Requests
    @GetMapping("/doctor/{doctorName}")
    public ResponseEntity<?> getDoctorLabRequests(
            @PathVariable String doctorName) {

        return ResponseEntity.ok(
                labRequestService.getDoctorLabRequests(
                        doctorName
                )
        );
    }

    // Patient's Lab Requests
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<?> getPatientLabRequests(
            @PathVariable String patientId) {

        return ResponseEntity.ok(
                labRequestService.getPatientLabRequests(
                        patientId
                )
        );
    }

    // Pending Requests for Lab Technician
    @GetMapping("/pending")
    public ResponseEntity<?> getPendingRequests() {

        return ResponseEntity.ok(
                labRequestService.getPendingRequests()
        );
    }
    // In Progress Requests
    @GetMapping("/in-progress")
    public ResponseEntity<?> getInProgressRequests() {

        return ResponseEntity.ok(
                labRequestService.getInProgressRequests()
        );

    }
    // Accept Lab Request
    @PutMapping("/{requestId}/accept")
    public ResponseEntity<?> acceptRequest(
            @PathVariable String requestId) {

        return ResponseEntity.ok(
                labRequestService.acceptRequest(requestId)
        );
    }
}