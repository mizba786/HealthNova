package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.entity.TechnicianLabTest;
import com.healthnova.hospitalmanagement.repository.TechnicianLabTestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TechnicianLabTestService {

    @Autowired
    private TechnicianLabTestRepository technicianLabTestRepository;

    // Assign Lab Test To Technician
    public TechnicianLabTest assignLabTest(
            String technicianId,
            String labTestId) {

        if (technicianLabTestRepository
                .existsByTechnicianIdAndLabTestId(
                        technicianId,
                        labTestId)) {

            throw new RuntimeException(
                    "Lab Test Already Assigned"
            );
        }

        TechnicianLabTest mapping =
                new TechnicianLabTest();

        mapping.setTechnicianId(
                technicianId
        );

        mapping.setLabTestId(
                labTestId
        );

        return technicianLabTestRepository.save(
                mapping
        );
    }

    // View All Assignments
    public List<TechnicianLabTest> getAllAssignments() {

        return technicianLabTestRepository.findAll();
    }

    // View All Tests Assigned To Technician
    public List<TechnicianLabTest> getTechnicianTests(
            String technicianId) {

        return technicianLabTestRepository.findByTechnicianId(
                technicianId
        );
    }

    // View All Technicians Assigned To Lab Test
    public List<TechnicianLabTest> getLabTestTechnicians(
            String labTestId) {

        return technicianLabTestRepository.findByLabTestId(
                labTestId
        );
    }

    // Remove Assignment
    public void removeAssignment(
            Long id) {

        technicianLabTestRepository.deleteById(
                id
        );
    }
}