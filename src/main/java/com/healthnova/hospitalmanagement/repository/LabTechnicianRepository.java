package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.LabTechnician;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabTechnicianRepository
        extends JpaRepository<LabTechnician, Long> {

    LabTechnician findByTechnicianId(
            String technicianId
    );

    LabTechnician findByEmail(
            String email
    );

    List<LabTechnician> findByDepartment(
            String department
    );
}