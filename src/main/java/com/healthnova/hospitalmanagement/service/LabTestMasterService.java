package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.entity.LabTestMaster;
import com.healthnova.hospitalmanagement.repository.LabTestMasterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LabTestMasterService {

    @Autowired
    private LabTestMasterRepository labTestMasterRepository;

    // Get All Active Lab Tests
    public List<LabTestMaster> getAllLabTests() {

        return labTestMasterRepository.findByStatus("ACTIVE");
    }

    // Get Single Lab Test
    public LabTestMaster getLabTest(String labTestId) {

        return labTestMasterRepository.findByLabTestId(labTestId);
    }
}