package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.LabRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabRequestRepository
        extends JpaRepository<LabRequest, Long> {

    List<LabRequest> findByAppointmentId(
            String appointmentId
    );

    LabRequest findByRequestId(
            String requestId
    );

    List<LabRequest> findByPatientId(
            String patientId
    );

    List<LabRequest> findByDoctorName(
            String doctorName
    );

    List<LabRequest> findByStatus(
            String status
    );

    long countByStatus(
            String status
    );

    LabRequest findByAppointmentIdAndLabTestId(
            String appointmentId,
            String labTestId
    );

    // ⭐ NEW METHOD
    List<LabRequest> findByLabTestIdInAndStatus(
            List<String> labTestIds,
            String status
    );

}