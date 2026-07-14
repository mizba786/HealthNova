package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.TechnicianLabTest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TechnicianLabTestRepository
        extends JpaRepository<TechnicianLabTest, Long> {

    List<TechnicianLabTest> findByTechnicianId(
            String technicianId
    );

    List<TechnicianLabTest> findByLabTestId(
            String labTestId
    );

    TechnicianLabTest findByTechnicianIdAndLabTestId(
            String technicianId,
            String labTestId
    );

    boolean existsByTechnicianIdAndLabTestId(
            String technicianId,
            String labTestId
    );

    void deleteByTechnicianId(
            String technicianId
    );
}