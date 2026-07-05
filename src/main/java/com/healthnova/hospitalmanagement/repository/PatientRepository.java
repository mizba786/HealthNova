package com.healthnova.hospitalmanagement.repository;
import java.util.List;


import com.healthnova.hospitalmanagement.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface PatientRepository
        extends JpaRepository<Patient, Long> {

    Patient findByPatientId(String patientId);
    List<Patient> findByNameContainingIgnoreCase(String name);

    Patient findByPhoneNumber(String phoneNumber);
    long countByGender(String gender);

    long countByRegisteredAtBetween(
            LocalDateTime start,
            LocalDateTime end
    );

    List<Patient> findTop5ByOrderByRegisteredAtDesc();
}