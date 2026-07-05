package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.dto.CreateLabRequestRequest;
import com.healthnova.hospitalmanagement.entity.Appointment;
import com.healthnova.hospitalmanagement.entity.LabRequest;
import com.healthnova.hospitalmanagement.entity.LabTestMaster;
import com.healthnova.hospitalmanagement.entity.MedicalNote;
import com.healthnova.hospitalmanagement.repository.AppointmentRepository;
import com.healthnova.hospitalmanagement.repository.LabRequestRepository;
import com.healthnova.hospitalmanagement.repository.LabTestMasterRepository;
import com.healthnova.hospitalmanagement.repository.MedicalNoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.healthnova.hospitalmanagement.entity.User;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LabRequestService {
    @Autowired
    private UserService userService;
    @Autowired
    private LabRequestRepository labRequestRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private LabTestMasterRepository labTestMasterRepository;

    @Autowired
    private MedicalNoteRepository medicalNoteRepository;

    // Create Lab Request
    public LabRequest createLabRequest(
            CreateLabRequestRequest request) {

        Appointment appointment =
                appointmentRepository.findByAppointmentId(
                        request.getAppointmentId()
                );

        if (appointment == null) {
            throw new RuntimeException(
                    "Appointment Not Found"
            );
        }

        if (!"COMPLETED".equals(
                appointment.getStatus())) {

            throw new RuntimeException(
                    "Lab Request Can Be Created Only After Appointment Is Completed"
            );
        }

        MedicalNote medicalNote =
                medicalNoteRepository.findByAppointmentId(
                        request.getAppointmentId()
                );

        if (medicalNote == null) {

            throw new RuntimeException(
                    "Create Medical Note Before Ordering Lab Test"
            );
        }

        LabTestMaster labTest =
                labTestMasterRepository.findByLabTestId(
                        request.getLabTestId()
                );

        if (labTest == null) {

            throw new RuntimeException(
                    "Lab Test Not Found"
            );
        }

        if (!"ACTIVE".equals(
                labTest.getStatus())) {

            throw new RuntimeException(
                    "Lab Test Is Inactive"
            );
        }

        LabRequest existingRequest =
                labRequestRepository.findByAppointmentIdAndLabTestId(
                        request.getAppointmentId(),
                        request.getLabTestId()
                );

        if (existingRequest != null) {

            throw new RuntimeException(
                    "This Lab Test Is Already Requested"
            );
        }

        LabRequest labRequest =
                new LabRequest();

        long count =
                labRequestRepository.count();

        labRequest.setRequestId(
                "LABREQ" + String.format("%04d",
                        count + 1)
        );

        labRequest.setLabTestId(
                labTest.getLabTestId()
        );

        labRequest.setTestName(
                labTest.getTestName()
        );

        labRequest.setTestCategory(
                labTest.getCategory()
        );

        labRequest.setAppointmentId(
                appointment.getAppointmentId()
        );

        labRequest.setPatientId(
                appointment.getPatientId()
        );

        labRequest.setPatientName(
                appointment.getPatientName()
        );

        labRequest.setDoctorName(
                appointment.getDoctorName()
        );

        labRequest.setPriority(
                request.getPriority()
        );

        labRequest.setStatus(
                "PENDING"
        );

        labRequest.setRequestedAt(
                LocalDateTime.now()
        );

        return labRequestRepository.save(
                labRequest
        );
    }

    // View All Requests
    public List<LabRequest> getAllLabRequests() {

        return labRequestRepository.findAll();
    }

    // View Single Request
    public LabRequest getLabRequest(String requestId) {

        LabRequest request =
                labRequestRepository.findByRequestId(
                        requestId
                );

        if (request == null) {

            throw new RuntimeException(
                    "Lab Request Not Found"
            );
        }

        return request;
    }
    // Doctor Requests
    public List<LabRequest> getDoctorLabRequests(
            String doctorName) {

        return labRequestRepository.findByDoctorName(
                doctorName
        );
    }

    // Patient Requests
    public List<LabRequest> getPatientLabRequests(
            String patientId) {

        return labRequestRepository.findByPatientId(
                patientId
        );
    }

    // Pending Requests
    public List<LabRequest> getPendingRequests() {

        return labRequestRepository.findByStatus(
                "PENDING"
        );
    }

    // Accept Request
    public LabRequest acceptRequest(
            String requestId) {

        LabRequest request =
                labRequestRepository.findByRequestId(
                        requestId
                );

        if (request == null) {

            throw new RuntimeException(
                    "Lab Request Not Found"
            );
        }

        if ("IN_PROGRESS".equals(
                request.getStatus())) {

            throw new RuntimeException(
                    "Request Already Accepted"
            );
        }

        if ("COMPLETED".equals(
                request.getStatus())) {

            throw new RuntimeException(
                    "Report Already Uploaded"
            );
        }

        request.setStatus(
                "IN_PROGRESS"
        );
        User loggedInUser =
                userService.getLoggedInUser();

        request.setTechnicianName(
                loggedInUser.getName()
        );
        return labRequestRepository.save(
                request
        );
    }
}