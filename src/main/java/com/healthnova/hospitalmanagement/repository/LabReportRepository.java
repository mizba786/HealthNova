package com.healthnova.hospitalmanagement.repository;
import java.time.LocalDateTime;
import com.healthnova.hospitalmanagement.entity.LabReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabReportRepository extends JpaRepository<LabReport, Long> {

    LabReport findByReportId(String reportId);

    LabReport findByRequestId(String requestId);

    List<LabReport> findByPatientId(String patientId);

    List<LabReport> findByDoctorName(String doctorName);
    List<LabReport> findByUploadedBy(String uploadedBy);
    long count();

    long countByUploadedAtBetween(
            LocalDateTime start,
            LocalDateTime end
    );
}