package com.healthnova.hospitalmanagement.dto;

public class CreateLabTestMasterRequest {

    private String testName;

    private String category;

    private Double price;


    public CreateLabTestMasterRequest() {
    }

    public String getTestName() {
        return testName;
    }

    public void setTestName(String testName) {
        this.testName = testName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }


}