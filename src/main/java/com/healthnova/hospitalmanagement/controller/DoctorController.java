package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.entity.Doctor;
import com.healthnova.hospitalmanagement.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin("*")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @PostMapping
    public Doctor addDoctor(
            @RequestBody Doctor doctor) {

        return doctorService.addDoctor(
                doctor
        );
    }

    @GetMapping
    public List<Doctor> getAllDoctors() {

        return doctorService.getAllDoctors();
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(
            @PathVariable Long id) {

        return doctorService.getDoctorById(
                id
        );
    }

    @PutMapping("/{id}")
    public Doctor updateDoctor(
            @PathVariable Long id,
            @RequestBody Doctor doctor) {

        return doctorService.updateDoctor(
                id,
                doctor
        );
    }

    @DeleteMapping("/{id}")
    public String deleteDoctor(
            @PathVariable Long id) {

        return doctorService.deleteDoctor(
                id
        );
    }

    @GetMapping("/search")
    public List<Doctor> searchDoctor(
            @RequestParam String name) {

        return doctorService.searchDoctor(
                name
        );
    }
}