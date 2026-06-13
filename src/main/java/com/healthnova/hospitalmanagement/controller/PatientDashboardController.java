package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/patients")
public class PatientDashboardController {

    @Autowired
    private PatientRepository patientRepository;

    @GetMapping("/dashboard")
    public Map<String, Object> getDashboard() {

        Map<String, Object> data = new HashMap<>();

        data.put("totalPatients",
                patientRepository.count());

        data.put("malePatients",
                patientRepository.countByGender("Male"));

        data.put("femalePatients",
                patientRepository.countByGender("Female"));

        LocalDate today = LocalDate.now();

        data.put("patientsAddedToday",
                patientRepository.countByCreatedAtBetween(
                        today.atStartOfDay(),
                        today.plusDays(1).atStartOfDay()
                ));

        LocalDate firstDayOfMonth =
                LocalDate.now().withDayOfMonth(1);

        data.put("patientsAddedThisMonth",
                patientRepository.countByCreatedAtBetween(
                        firstDayOfMonth.atStartOfDay(),
                        LocalDateTime.now()
                ));

        Map<String, Long> bloodGroups = new HashMap<>();

        bloodGroups.put("A+",
                patientRepository.countByBloodGroup("A+"));

        bloodGroups.put("A-",
                patientRepository.countByBloodGroup("A-"));

        bloodGroups.put("B+",
                patientRepository.countByBloodGroup("B+"));

        bloodGroups.put("B-",
                patientRepository.countByBloodGroup("B-"));

        bloodGroups.put("AB+",
                patientRepository.countByBloodGroup("AB+"));

        bloodGroups.put("AB-",
                patientRepository.countByBloodGroup("AB-"));

        bloodGroups.put("O+",
                patientRepository.countByBloodGroup("O+"));

        bloodGroups.put("O-",
                patientRepository.countByBloodGroup("O-"));

        data.put("bloodGroupDistribution", bloodGroups);

        return data;
    }

}