package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/doctors")
public class DoctorDashboardController {

    @Autowired
    private DoctorRepository doctorRepository;

    @GetMapping("/dashboard")
    public Map<String, Object> getDashboard() {

        Map<String, Object> data = new HashMap<>();

        data.put("totalDoctors",
                doctorRepository.count());

        data.put("maleDoctors",
                doctorRepository.countByGender("Male"));

        data.put("femaleDoctors",
                doctorRepository.countByGender("Female"));

        data.put("availableDoctors",
                doctorRepository.countByAvailability("Available"));

        data.put("unavailableDoctors",
                doctorRepository.countByAvailability("Unavailable"));

        LocalDate firstDayOfMonth =
                LocalDate.now().withDayOfMonth(1);

        data.put("doctorsAddedThisMonth",
                doctorRepository.countByCreatedAtBetween(
                        firstDayOfMonth.atStartOfDay(),
                        LocalDateTime.now()
                ));

        Map<String, Long> departments =
                new HashMap<>();

        departments.put(
                "Cardiology",
                doctorRepository.countByDepartment("Cardiology")
        );

        departments.put(
                "Neurology",
                doctorRepository.countByDepartment("Neurology")
        );

        departments.put(
                "Orthopedics",
                doctorRepository.countByDepartment("Orthopedics")
        );

        departments.put(
                "Pediatrics",
                doctorRepository.countByDepartment("Pediatrics")
        );

        departments.put(
                "General Medicine",
                doctorRepository.countByDepartment("General Medicine")
        );

        data.put(
                "departmentDistribution",
                departments
        );

        return data;
    }
}