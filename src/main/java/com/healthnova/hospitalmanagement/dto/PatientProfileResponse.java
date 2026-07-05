package com.healthnova.hospitalmanagement.dto;

import com.healthnova.hospitalmanagement.entity.Appointment;
import com.healthnova.hospitalmanagement.entity.Billing;
import com.healthnova.hospitalmanagement.entity.LabReport;
import com.healthnova.hospitalmanagement.entity.LabRequest;
import com.healthnova.hospitalmanagement.entity.MedicalNote;
import com.healthnova.hospitalmanagement.entity.Patient;
import com.healthnova.hospitalmanagement.entity.Prescription;
import com.healthnova.hospitalmanagement.entity.PrescriptionItem;

import java.util.List;

public class PatientProfileResponse {

    private Patient patient;

    private List<Appointment> appointments;

    private List<MedicalNote> medicalNotes;

    private List<Prescription> prescriptions;

    private List<PrescriptionItem> prescriptionItems;

    private List<LabRequest> labRequests;

    private List<LabReport> labReports;

    private List<Billing> bills;

    public PatientProfileResponse() {
    }

    public PatientProfileResponse(
            Patient patient,
            List<Appointment> appointments,
            List<MedicalNote> medicalNotes,
            List<Prescription> prescriptions,
            List<PrescriptionItem> prescriptionItems,
            List<LabRequest> labRequests,
            List<LabReport> labReports,
            List<Billing> bills) {

        this.patient = patient;
        this.appointments = appointments;
        this.medicalNotes = medicalNotes;
        this.prescriptions = prescriptions;
        this.prescriptionItems = prescriptionItems;
        this.labRequests = labRequests;
        this.labReports = labReports;
        this.bills = bills;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    public void setAppointments(List<Appointment> appointments) {
        this.appointments = appointments;
    }

    public List<MedicalNote> getMedicalNotes() {
        return medicalNotes;
    }

    public void setMedicalNotes(List<MedicalNote> medicalNotes) {
        this.medicalNotes = medicalNotes;
    }

    public List<Prescription> getPrescriptions() {
        return prescriptions;
    }

    public void setPrescriptions(List<Prescription> prescriptions) {
        this.prescriptions = prescriptions;
    }

    public List<PrescriptionItem> getPrescriptionItems() {
        return prescriptionItems;
    }

    public void setPrescriptionItems(List<PrescriptionItem> prescriptionItems) {
        this.prescriptionItems = prescriptionItems;
    }

    public List<LabRequest> getLabRequests() {
        return labRequests;
    }

    public void setLabRequests(List<LabRequest> labRequests) {
        this.labRequests = labRequests;
    }

    public List<LabReport> getLabReports() {
        return labReports;
    }

    public void setLabReports(List<LabReport> labReports) {
        this.labReports = labReports;
    }

    public List<Billing> getBills() {
        return bills;
    }

    public void setBills(List<Billing> bills) {
        this.bills = bills;
    }
}