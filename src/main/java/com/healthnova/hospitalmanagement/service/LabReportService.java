package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.dto.UploadLabReportRequest;
import com.healthnova.hospitalmanagement.entity.LabReport;
import com.healthnova.hospitalmanagement.entity.LabRequest;
import com.healthnova.hospitalmanagement.entity.User;
import com.healthnova.hospitalmanagement.repository.LabReportRepository;
import com.healthnova.hospitalmanagement.repository.LabRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.healthnova.hospitalmanagement.entity.LabTest;
import com.healthnova.hospitalmanagement.repository.LabTestRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LabReportService {
    @Autowired
    private LabTestRepository labTestRepository;
    @Autowired
    private LabReportRepository labReportRepository;

    @Autowired
    private LabRequestRepository labRequestRepository;

    @Autowired
    private UserService userService;

    // Upload Lab Report
    public LabReport uploadReport(
            UploadLabReportRequest request) {

        LabRequest labRequest =
                labRequestRepository.findByRequestId(
                        request.getRequestId()
                );

        if (labRequest == null) {

            throw new RuntimeException(
                    "Lab Request Not Found"
            );
        }

        // Duplicate Report Check
        LabReport existingReport =
                labReportRepository.findByRequestId(
                        request.getRequestId()
                );

        if (existingReport != null) {

            throw new RuntimeException(
                    "Lab Report Already Uploaded"
            );
        }

        // Request Must Be Accepted First
        if (!"IN_PROGRESS".equals(
                labRequest.getStatus())) {

            throw new RuntimeException(
                    "Please Accept Request First"
            );
        }

        User loggedInUser =
                userService.getLoggedInUser();

        LabReport labReport =
                new LabReport();

        long count =
                labReportRepository.count();

        labReport.setReportId(
                "LAB" + String.format("%04d",
                        count + 1)
        );

        labReport.setRequestId(
                labRequest.getRequestId()
        );

        labReport.setAppointmentId(
                labRequest.getAppointmentId()
        );

        labReport.setPatientId(
                labRequest.getPatientId()
        );

        labReport.setPatientName(
                labRequest.getPatientName()
        );

        labReport.setDoctorName(
                labRequest.getDoctorName()
        );

        labReport.setTestName(
                labRequest.getTestName()
        );

        labReport.setTestResult(
                request.getTestResult()
        );

        labReport.setRemarks(
                request.getRemarks()
        );

        labReport.setUploadedBy(
                loggedInUser.getName()
        );

        labReport.setUploadedAt(
                LocalDateTime.now()
        );

        labRequest.setStatus(
                "COMPLETED"
        );

        labRequestRepository.save(
                labRequest
        );
        LabTest existing =
                labTestRepository
                        .findByPatientIdAndTestNameAndTestDate(
                                labRequest.getPatientId(),
                                labRequest.getTestName(),
                                LocalDate.now()
                        );

        if (existing != null) {

            throw new RuntimeException(
                    "Lab Test Already Exists"
            );
        }
        LabTest labTest =
                new LabTest();
        labTest.setLabTestId(
                labRequest.getLabTestId()
        );

        labTest.setPatientId(
                labRequest.getPatientId()
        );

        labTest.setPatientName(
                labRequest.getPatientName()
        );

        labTest.setDoctorName(
                labRequest.getDoctorName()
        );

        labTest.setTestName(
                labRequest.getTestName()
        );

        labTest.setResult(
                request.getTestResult()
        );

        labTest.setStatus(
                "COMPLETED"
        );

        labTest.setTestDate(
                LocalDate.now()
        );

        labTestRepository.save(
                labTest
        );
        return labReportRepository.save(
                labReport
        );
    }

    // View All Reports
    public List<LabReport> getAllReports() {

        return labReportRepository.findAll();
    }

    // View Single Report
    public LabReport getReport(
            String reportId) {

        return labReportRepository.findByReportId(
                reportId
        );
    }

    // Patient Reports
    public List<LabReport> getPatientReports(
            String patientId) {

        return labReportRepository.findByPatientId(
                patientId
        );
    }

    // Doctor Reports
    public List<LabReport> getDoctorReports(
            String doctorName) {

        return labReportRepository.findByDoctorName(
                doctorName
        );
    }

    // Logged In Lab Technician Reports
    public List<LabReport> getMyUploadedReports() {

        User loggedInUser =
                userService.getLoggedInUser();

        return labReportRepository.findByUploadedBy(
                loggedInUser.getName()
        );
    }

    // Patient Report History
    public List<LabReport> getPatientReportHistory(
            String patientId) {

        return labReportRepository.findByPatientId(
                patientId
        );
    }
}