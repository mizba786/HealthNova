package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.entity.LabTechnician;
import com.healthnova.hospitalmanagement.service.LabTechnicianService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lab-technicians")
@CrossOrigin("*")
public class LabTechnicianController {

    @Autowired
    private LabTechnicianService labTechnicianService;

    // Register Lab Technician
    @PostMapping
    public ResponseEntity<?> registerLabTechnician(
            @RequestBody LabTechnician technician) {

        return ResponseEntity.ok(
                labTechnicianService.registerLabTechnician(technician)
        );
    }

    // View All Lab Technicians
    @GetMapping
    public ResponseEntity<?> getAllLabTechnicians() {

        return ResponseEntity.ok(
                labTechnicianService.getAllLabTechnicians()
        );
    }

    // View Technician By Technician ID
    @GetMapping("/{technicianId}")
    public ResponseEntity<?> getLabTechnician(
            @PathVariable String technicianId) {

        return ResponseEntity.ok(
                labTechnicianService.getLabTechnician(technicianId)
        );
    }

    // Search By Department
    @GetMapping("/department/{department}")
    public ResponseEntity<?> getByDepartment(
            @PathVariable String department) {

        return ResponseEntity.ok(
                labTechnicianService.getByDepartment(department)
        );
    }
}