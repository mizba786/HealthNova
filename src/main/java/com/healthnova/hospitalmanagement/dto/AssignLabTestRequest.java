package com.healthnova.hospitalmanagement.dto;

public class AssignLabTestRequest {

    private String technicianId;

    private String labTestId;

    public AssignLabTestRequest() {
    }

    public String getTechnicianId() {
        return technicianId;
    }

    public void setTechnicianId(String technicianId) {
        this.technicianId = technicianId;
    }

    public String getLabTestId() {
        return labTestId;
    }

    public void setLabTestId(String labTestId) {
        this.labTestId = labTestId;
    }
}