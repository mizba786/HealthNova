package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.entity.LabTechnician;
import com.healthnova.hospitalmanagement.repository.LabTechnicianRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LabTechnicianService {

    @Autowired
    private LabTechnicianRepository labTechnicianRepository;

    // Register Lab Technician
    public LabTechnician registerLabTechnician(LabTechnician technician) {

        long count = labTechnicianRepository.count();

        String technicianId =
                "LABTECH" + String.format("%04d", count + 1);

        technician.setTechnicianId(technicianId);

        return labTechnicianRepository.save(technician);
    }

    // View All Lab Technicians
    public List<LabTechnician> getAllLabTechnicians() {

        return labTechnicianRepository.findAll();
    }

    // View Technician By Technician ID
    public LabTechnician getLabTechnician(String technicianId) {

        return labTechnicianRepository.findByTechnicianId(
                technicianId
        );
    }

    // Search By Department
    public List<LabTechnician> getByDepartment(
            String department) {

        return labTechnicianRepository.findByDepartment(
                department
        );
    }

    // Find Technician By Email
    public LabTechnician getByEmail(
            String email) {

        return labTechnicianRepository.findByEmail(
                email
        );
    }
}