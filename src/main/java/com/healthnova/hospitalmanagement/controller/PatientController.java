package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.dto.PatientProfileResponse;
import com.healthnova.hospitalmanagement.entity.Patient;
import com.healthnova.hospitalmanagement.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin("*")
public class PatientController {

    @Autowired
    private PatientService patientService;

    // ADD PATIENT
    @PostMapping
    public ResponseEntity<?> addPatient(
            @RequestBody Patient patient) {

        try {

            return ResponseEntity.ok(
                    patientService.addPatient(patient)
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // GET ALL PATIENTS
    @GetMapping
    public ResponseEntity<?> getAllPatients() {

        return ResponseEntity.ok(
                patientService.getAllPatients()
        );
    }

    // GET PATIENT BY ID
    @GetMapping("/{patientId}")
    public ResponseEntity<?> getPatient(
            @PathVariable String patientId) {

        try {

            return ResponseEntity.ok(
                    patientService.getPatientByPatientId(
                            patientId
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // UPDATE PATIENT
    @PutMapping("/{patientId}")
    public ResponseEntity<?> updatePatient(
            @PathVariable String patientId,
            @RequestBody Patient patient) {

        try {

            return ResponseEntity.ok(
                    patientService.updatePatient(
                            patientId,
                            patient
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // DELETE PATIENT
    @DeleteMapping("/{patientId}")
    public ResponseEntity<?> deletePatient(
            @PathVariable String patientId) {

        try {

            patientService.deletePatient(
                    patientId
            );

            return ResponseEntity.ok(
                    "Patient Deleted Successfully"
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // COMPLETE PATIENT PROFILE
    @GetMapping("/profile/{patientId}")
    public ResponseEntity<?> getPatientProfile(
            @PathVariable String patientId) {

        try {

            return ResponseEntity.ok(
                    patientService.getPatientProfile(
                            patientId
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // SEARCH PATIENT BY ID
    @GetMapping("/search/id/{patientId}")
    public ResponseEntity<?> searchPatientById(
            @PathVariable String patientId) {

        try {

            return ResponseEntity.ok(
                    patientService.searchPatientById(
                            patientId
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // SEARCH PATIENT BY NAME
    @GetMapping("/search/name/{name}")
    public ResponseEntity<?> searchPatientByName(
            @PathVariable String name) {

        try {

            return ResponseEntity.ok(
                    patientService.searchPatientByName(
                            name
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

}