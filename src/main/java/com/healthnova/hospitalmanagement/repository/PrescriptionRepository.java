package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface PrescriptionRepository
        extends JpaRepository<Prescription, Long> {

    List<Prescription>
    findByPatientNameContainingIgnoreCase(
            String patientName);

    List<Prescription>
    findByDoctorNameContainingIgnoreCase(
            String doctorName);

    List<Prescription>
    findByPrescriptionIdContainingIgnoreCase(
            String prescriptionId);

    long countByPrescriptionDate(
            LocalDate prescriptionDate);
}