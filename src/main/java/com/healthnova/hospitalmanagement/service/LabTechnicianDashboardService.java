package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.dto.LabTechnicianDashboardResponse;
import com.healthnova.hospitalmanagement.repository.LabReportRepository;
import com.healthnova.hospitalmanagement.repository.LabRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class LabTechnicianDashboardService {

    @Autowired
    private LabRequestRepository labRequestRepository;

    @Autowired
    private LabReportRepository labReportRepository;

    public LabTechnicianDashboardResponse getDashboard() {

        long pendingRequests =
                labRequestRepository.countByStatus("PENDING");

        // We'll implement this properly after adding IN_PROGRESS
        long inProgressTests =
                labRequestRepository.countByStatus("IN_PROGRESS");

        long completedReports =
                labRequestRepository.countByStatus("COMPLETED");

        LocalDate today = LocalDate.now();

        LocalDateTime start =
                today.atStartOfDay();

        LocalDateTime end =
                today.atTime(23,59,59);

        long todayReports =
                labReportRepository.countByUploadedAtBetween(
                        start,
                        end
                );

        long totalReportsUploaded =
                labReportRepository.count();

        return new LabTechnicianDashboardResponse(
                pendingRequests,
                inProgressTests,
                completedReports,
                todayReports,
                totalReportsUploaded
        );
    }
}