package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.entity.LabTest;
import com.healthnova.hospitalmanagement.service.LabTestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.healthnova.hospitalmanagement.dto.LabDashboardResponse;
import java.util.List;
import org.springframework.http.ResponseEntity;
@RestController
@RequestMapping("/api/lab-tests")
public class LabTestController {

    @Autowired
    private LabTestService labTestService;


    @PostMapping
    public LabTest createLabTest(
            @RequestBody LabTest labTest) {

        return labTestService.saveLabTest(
                labTest);
    }

    @GetMapping
    public List<LabTest> getAllLabTests() {

        return labTestService.getAllLabTests();
    }

    @GetMapping("/{id}")
    public LabTest getLabTestById(
            @PathVariable Long id) {

        return labTestService.getLabTestById(
                id);
    }

    @PutMapping("/{id}")
    public LabTest updateLabTest(
            @PathVariable Long id,
            @RequestBody LabTest labTest) {

        return labTestService.updateLabTest(
                id,
                labTest);
    }

    @DeleteMapping("/{id}")
    public String deleteLabTest(
            @PathVariable Long id) {

        labTestService.deleteLabTest(id);

        return "Lab Test deleted successfully";
    }

    @GetMapping("/search/patient")
    public List<LabTest> searchByPatientName(
            @RequestParam String patientName) {

        return labTestService.searchByPatientName(
                patientName);
    }

    @GetMapping("/search/test")
    public List<LabTest> searchByTestName(
            @RequestParam String testName) {

        return labTestService.searchByTestName(
                testName);
    }
    @GetMapping("/dashboard")
    public LabDashboardResponse getDashboard() {

        return labTestService.getDashboardData();
    }

    @GetMapping("/patient/{patientId}")
    public List<LabTest> getLabTestsByPatientId(
            @PathVariable String patientId) {

        return labTestService
                .getLabTestsByPatientId(patientId);
    }
}