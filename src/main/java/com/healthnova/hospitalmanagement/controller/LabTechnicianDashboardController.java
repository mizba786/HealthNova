package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.dto.LabTechnicianDashboardResponse;
import com.healthnova.hospitalmanagement.service.LabTechnicianDashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lab-technician/dashboard")
@CrossOrigin("*")
public class LabTechnicianDashboardController {

    @Autowired
    private LabTechnicianDashboardService dashboardService;

    @GetMapping
    public ResponseEntity<LabTechnicianDashboardResponse> getDashboard() {

        return ResponseEntity.ok(
                dashboardService.getDashboard()
        );
    }
}