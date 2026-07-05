package com.healthnova.hospitalmanagement.service;
import com.healthnova.hospitalmanagement.dto.LabDashboardResponse;
import java.time.LocalDate;
import com.healthnova.hospitalmanagement.entity.LabTest;
import com.healthnova.hospitalmanagement.repository.LabTestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LabTestService {

    @Autowired
    private LabTestRepository labTestRepository;

    public LabTest saveLabTest(LabTest labTest) {
        return labTestRepository.save(labTest);
    }

    public List<LabTest> getAllLabTests() {
        return labTestRepository.findAll();
    }

    public LabTest getLabTestById(Long id) {
        return labTestRepository.findById(id).orElse(null);
    }

    public LabTest updateLabTest(Long id, LabTest labTest) {

        LabTest existingLabTest =
                labTestRepository.findById(id).orElse(null);

        if (existingLabTest == null) {
            return null;
        }

        existingLabTest.setLabTestId(
                labTest.getLabTestId());

        existingLabTest.setPatientId(
                labTest.getPatientId());

        existingLabTest.setPatientName(
                labTest.getPatientName());

        existingLabTest.setDoctorName(
                labTest.getDoctorName());

        existingLabTest.setTestName(
                labTest.getTestName());

        existingLabTest.setResult(
                labTest.getResult());

        existingLabTest.setStatus(
                labTest.getStatus());

        existingLabTest.setTestDate(
                labTest.getTestDate());

        return labTestRepository.save(
                existingLabTest);
    }

    public void deleteLabTest(Long id) {
        labTestRepository.deleteById(id);
    }

    public List<LabTest> searchByPatientName(
            String patientName) {

        return labTestRepository
                .findByPatientNameContainingIgnoreCase(
                        patientName);
    }

    public List<LabTest> searchByTestName(
            String testName) {

        return labTestRepository
                .findByTestNameContainingIgnoreCase(
                        testName);
    }
    public LabDashboardResponse getDashboardData() {

        LabDashboardResponse response =
                new LabDashboardResponse();

        response.setTotalTests(
                labTestRepository.count());

        response.setPendingTests(
                labTestRepository.countByStatus(
                        "PENDING"));

        response.setCompletedTests(
                labTestRepository.countByStatus(
                        "COMPLETED"));

        response.setTodayTests(
                labTestRepository.countByTestDate(
                        LocalDate.now()));

        return response;
    }
    public List<LabTest> getLabTestsByPatientId(
            String patientId) {

        return labTestRepository
                .findByPatientId(patientId);
    }
}