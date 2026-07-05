package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.LabTestMaster;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabTestMasterRepository
        extends JpaRepository<LabTestMaster, Long> {

    LabTestMaster findByLabTestId(String labTestId);

    LabTestMaster findByTestName(String testName);

    List<LabTestMaster> findByStatus(String status);
    
}