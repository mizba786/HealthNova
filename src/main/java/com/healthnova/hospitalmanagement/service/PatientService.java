package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.entity.Patient;
import com.healthnova.hospitalmanagement.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    public Patient addPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Patient getPatientById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Patient Not Found"));
    }

    public Patient updatePatient(Long id, Patient patient) {

        Patient existingPatient =
                patientRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Patient Not Found"));

        existingPatient.setPatientName(patient.getPatientName());
        existingPatient.setAge(patient.getAge());
        existingPatient.setGender(patient.getGender());
        existingPatient.setPhoneNumber(patient.getPhoneNumber());
        existingPatient.setEmail(patient.getEmail());
        existingPatient.setAddress(patient.getAddress());
        existingPatient.setMedicalHistory(patient.getMedicalHistory());
        existingPatient.setReport(patient.getReport());
        existingPatient.setStatus(patient.getStatus());

        return patientRepository.save(existingPatient);
    }

    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }
}