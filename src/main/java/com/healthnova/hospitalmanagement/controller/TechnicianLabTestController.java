package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.dto.AssignLabTestRequest;
import com.healthnova.hospitalmanagement.service.TechnicianLabTestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/technician-lab-tests")
@CrossOrigin("*")
public class TechnicianLabTestController {

    @Autowired
    private TechnicianLabTestService technicianLabTestService;

    // Assign Lab Test
    @PostMapping("/assign")
    public ResponseEntity<?> assignLabTest(
            @RequestBody AssignLabTestRequest request) {

        return ResponseEntity.ok(
                technicianLabTestService.assignLabTest(
                        request.getTechnicianId(),
                        request.getLabTestId()
                )
        );
    }

    // View All Assignments
    @GetMapping
    public ResponseEntity<?> getAllAssignments() {

        return ResponseEntity.ok(
                technicianLabTestService.getAllAssignments()
        );
    }

    // View Tests Assigned To Technician
    @GetMapping("/technician/{technicianId}")
    public ResponseEntity<?> getTechnicianTests(
            @PathVariable String technicianId) {

        return ResponseEntity.ok(
                technicianLabTestService.getTechnicianTests(
                        technicianId
                )
        );
    }

    // View Technicians Assigned To Lab Test
    @GetMapping("/lab-test/{labTestId}")
    public ResponseEntity<?> getLabTestTechnicians(
            @PathVariable String labTestId) {

        return ResponseEntity.ok(
                technicianLabTestService.getLabTestTechnicians(
                        labTestId
                )
        );
    }

    // Remove Assignment
    @DeleteMapping("/{id}")
    public ResponseEntity<?> removeAssignment(
            @PathVariable Long id) {

        technicianLabTestService.removeAssignment(id);

        return ResponseEntity.ok(
                "Assignment Removed Successfully"
        );
    }
}