package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.healthnova.hospitalmanagement.entity.Appointment;
import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin("*")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @GetMapping("/dashboard/{doctorName}")
    public ResponseEntity<?> getDashboard(
            @PathVariable String doctorName) {

        return ResponseEntity.ok(
                doctorService.getDashboard(
                        doctorName
                )
        );
    }
    @GetMapping("/appointments/{doctorName}")
    public ResponseEntity<?> getMyAppointments(
            @PathVariable String doctorName) {

        return ResponseEntity.ok(
                doctorService.getMyAppointments(
                        doctorName
                )
        );
    }
    @GetMapping("/patients/{doctorName}")
    public ResponseEntity<?> getMyPatients(
            @PathVariable String doctorName) {

        return ResponseEntity.ok(
                doctorService.getMyPatients(
                        doctorName
                )
        );
    }
    @GetMapping("/patient-profile/{patientId}")
    public ResponseEntity<?> getPatientProfile(
            @PathVariable String patientId) {

        return ResponseEntity.ok(
                doctorService.getPatientProfile(
                        patientId
                )
        );
    }
}