package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.entity.LabReport;
import com.healthnova.hospitalmanagement.service.LabReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.healthnova.hospitalmanagement.dto.UploadLabReportRequest;
@RestController
@RequestMapping("/api/lab-reports")
@CrossOrigin("*")
public class LabReportController {

    @Autowired
    private LabReportService labReportService;

    // Upload Lab Report
    @PostMapping
    public ResponseEntity<?> uploadReport(
            @RequestBody UploadLabReportRequest request) {

        try {

            return ResponseEntity.ok(
                    labReportService.uploadReport(
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    // View All Reports
    @GetMapping
    public ResponseEntity<?> getAllReports() {

        return ResponseEntity.ok(
                labReportService.getAllReports()
        );
    }

    // View Single Report
    @GetMapping("/{reportId}")
    public ResponseEntity<?> getReport(
            @PathVariable String reportId) {

        return ResponseEntity.ok(
                labReportService.getReport(reportId)
        );
    }

    // Patient Report History
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<?> getPatientReports(
            @PathVariable String patientId) {

        return ResponseEntity.ok(
                labReportService.getPatientReports(patientId)
        );
    }

    // Doctor Report History
    @GetMapping("/doctor/{doctorName}")
    public ResponseEntity<?> getDoctorReports(
            @PathVariable String doctorName) {

        return ResponseEntity.ok(
                labReportService.getDoctorReports(doctorName)
        );
    }

    // My Uploaded Reports
    @GetMapping("/my-reports")
    public ResponseEntity<?> getMyUploadedReports() {

        return ResponseEntity.ok(
                labReportService.getMyUploadedReports()
        );
    }

    // Patient Report History
    @GetMapping("/patient-history/{patientId}")
    public ResponseEntity<?> getPatientReportHistory(
            @PathVariable String patientId) {

        return ResponseEntity.ok(
                labReportService.getPatientReportHistory(patientId)
        );
    }
}