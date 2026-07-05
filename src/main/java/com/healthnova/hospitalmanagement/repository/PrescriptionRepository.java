package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrescriptionRepository
        extends JpaRepository<Prescription, Long> {

    Prescription findByPrescriptionId(
            String prescriptionId
    );

    List<Prescription> findByPatientId(
            String patientId
    );

    List<Prescription> findByDoctorName(
            String doctorName
    );

    List<Prescription> findByStatus(
            String status
    );
    List<Prescription> findByDispensedBy(
            String dispensedBy
    );
    Prescription findByAppointmentId(String appointmentId);


}