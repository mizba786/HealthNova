package com.healthnova.hospitalmanagement.dto;

public class CreateDepartmentRequest {

    private String departmentName;

    public CreateDepartmentRequest() {
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
}