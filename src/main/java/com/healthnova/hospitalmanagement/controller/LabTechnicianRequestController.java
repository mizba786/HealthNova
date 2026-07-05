package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.entity.LabRequest;
import com.healthnova.hospitalmanagement.service.LabRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lab-technician/requests")
@CrossOrigin("*")
public class LabTechnicianRequestController {

    @Autowired
    private LabRequestService labRequestService;

    // Pending Requests
    @GetMapping("/pending")
    public ResponseEntity<List<LabRequest>> getPendingRequests() {

        return ResponseEntity.ok(
                labRequestService.getPendingRequests()
        );
    }

}