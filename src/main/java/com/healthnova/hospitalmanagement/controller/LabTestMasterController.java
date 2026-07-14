package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.entity.LabTestMaster;
import com.healthnova.hospitalmanagement.service.LabTestMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lab-test-master")
public class LabTestMasterController {

    @Autowired
    private LabTestMasterService labTestMasterService;

    @GetMapping
    public List<LabTestMaster> getAllLabTests() {

        return labTestMasterService.getAllLabTests();
    }

    @GetMapping("/{labTestId}")
    public LabTestMaster getLabTest(
            @PathVariable String labTestId) {

        return labTestMasterService.getLabTest(labTestId);
    }
}