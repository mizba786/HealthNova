package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.entity.LabTechnician;
import com.healthnova.hospitalmanagement.repository.LabTechnicianRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import com.healthnova.hospitalmanagement.dto.CreateLabTechnicianRequest;
import com.healthnova.hospitalmanagement.entity.TechnicianLabTest;
import com.healthnova.hospitalmanagement.entity.User;
import com.healthnova.hospitalmanagement.repository.TechnicianLabTestRepository;
import com.healthnova.hospitalmanagement.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
@Service
public class LabTechnicianService {

    @Autowired
    private LabTechnicianRepository labTechnicianRepository;
    @Autowired
    private TechnicianLabTestRepository technicianLabTestRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Register Lab Technician
    public LabTechnician registerLabTechnician(
            CreateLabTechnicianRequest request) {

        LabTechnician technician =
                new LabTechnician();

        long count =
                labTechnicianRepository.count();

        String technicianId =
                "LABTECH" + String.format("%04d", count + 1);

        technician.setTechnicianId(technicianId);
        technician.setName(request.getName());
        technician.setEmail(request.getEmail());
        technician.setPhoneNumber(request.getPhoneNumber());
        technician.setGender(request.getGender());
        technician.setQualification(request.getQualification());
        technician.setDepartment(request.getDepartment());
        technician.setExperience(request.getExperience());
        technician.setShift(request.getShift());
        technician.setAddress(request.getAddress());

        LabTechnician savedTechnician =
                labTechnicianRepository.save(technician);

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        user.setRole("LAB_TECHNICIAN");
        user.setVerified(true);
        user.setActive(true);

        userRepository.save(user);

        TechnicianLabTest mapping =
                new TechnicianLabTest();

        mapping.setTechnicianId(
                savedTechnician.getTechnicianId()
        );

        mapping.setLabTestId(
                request.getLabTestId()
        );

        technicianLabTestRepository.save(mapping);

        return savedTechnician;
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