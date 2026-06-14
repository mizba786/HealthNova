package com.healthnova.hospitalmanagement.controller;
import com.healthnova.hospitalmanagement.service.PrescriptionPdfService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import com.healthnova.hospitalmanagement.entity.Prescription;
import com.healthnova.hospitalmanagement.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.healthnova.hospitalmanagement.dto.PrescriptionDashboardResponse;
@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionService prescriptionService;
    @Autowired
    private PrescriptionPdfService prescriptionPdfService;

    @PostMapping
    public Prescription createPrescription(
            @RequestBody Prescription prescription) {

        return prescriptionService.savePrescription(
                prescription);
    }

    @GetMapping
    public List<Prescription> getAllPrescriptions() {

        return prescriptionService.getAllPrescriptions();
    }

    @GetMapping("/{id}")
    public Prescription getPrescriptionById(
            @PathVariable Long id) {

        return prescriptionService.getPrescriptionById(id);
    }

    @PutMapping("/{id}")
    public Prescription updatePrescription(
            @PathVariable Long id,
            @RequestBody Prescription prescription) {

        return prescriptionService.updatePrescription(
                id, prescription);
    }

    @DeleteMapping("/{id}")
    public String deletePrescription(
            @PathVariable Long id) {

        prescriptionService.deletePrescription(id);

        return "Prescription deleted successfully";
    }

    @GetMapping("/search/patient")
    public List<Prescription> searchByPatientName(
            @RequestParam String patientName) {

        return prescriptionService.searchByPatientName(
                patientName);
    }

    @GetMapping("/search/doctor")
    public List<Prescription> searchByDoctorName(
            @RequestParam String doctorName) {

        return prescriptionService.searchByDoctorName(
                doctorName);
    }

    @GetMapping("/search/prescription")
    public List<Prescription> searchByPrescriptionId(
            @RequestParam String prescriptionId) {

        return prescriptionService.searchByPrescriptionId(
                prescriptionId);
    }
    @GetMapping("/dashboard")
    public PrescriptionDashboardResponse getDashboard() {

        return prescriptionService.getDashboardData();
    }
    @GetMapping("/pdf/{id}")
    public ResponseEntity<byte[]> generatePdf(
            @PathVariable Long id)
            throws Exception {

        byte[] pdf =
                prescriptionPdfService
                        .generatePrescriptionPdf(id);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=prescription.pdf")
                .contentType(
                        MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}