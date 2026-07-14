package com.healthnova.hospitalmanagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "technician_lab_test")
public class TechnicianLabTest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String technicianId;

    private String labTestId;

    public TechnicianLabTest() {
    }

    public Long getId() {
        return id;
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