package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.LabTest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface LabTestRepository
        extends JpaRepository<LabTest, Long> {

    List<LabTest> findByPatientNameContainingIgnoreCase(
            String patientName);

    List<LabTest> findByTestNameContainingIgnoreCase(
            String testName);

    long countByStatus(String status);

    long countByTestDate(LocalDate testDate);
    List<LabTest> findByPatientId(
            String patientId);
    LabTest findByPatientIdAndTestNameAndTestDate(
            String patientId,
            String testName,
            LocalDate testDate
    );
}