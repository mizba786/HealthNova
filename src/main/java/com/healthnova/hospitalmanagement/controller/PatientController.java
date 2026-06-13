package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.entity.Patient;
import com.healthnova.hospitalmanagement.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin("*")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @PostMapping
    public Patient addPatient(
            @RequestBody Patient patient) {

        return patientService.addPatient(patient);
    }

    @GetMapping
    public List<Patient> getAllPatients() {

        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    public Patient getPatientById(
            @PathVariable Long id) {

        return patientService.getPatientById(id);
    }

    @DeleteMapping("/{id}")
    public String deletePatient(
            @PathVariable Long id) {

        return patientService.deletePatient(id);
    }
    @PutMapping("/{id}")
    public Patient updatePatient(
            @PathVariable Long id,
            @RequestBody Patient patient) {

        return patientService.updatePatient(
                id,
                patient
        );
    }
    @GetMapping("/search")
    public List<Patient> searchPatients(
            @RequestParam String name) {

        return patientService.searchPatients(
                name
        );
    }
}