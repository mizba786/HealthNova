package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.entity.Patient;
import com.healthnova.hospitalmanagement.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    public Patient addPatient(Patient patient) {

        patient.setCreatedAt(
                LocalDateTime.now()
        );

        patientRepository.save(patient);

        return patient;
    }

    public List<Patient> getAllPatients() {

        return patientRepository.findAll();
    }

    public Patient getPatientById(Long id) {

        return patientRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Patient Not Found"
                        ));
    }

    public String deletePatient(Long id) {

        patientRepository.deleteById(id);

        return "Patient Deleted Successfully";
    }
    public Patient updatePatient(
            Long id,
            Patient updatedPatient) {

        Patient patient =
                patientRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Patient Not Found"
                                ));

        patient.setPatientId(
                updatedPatient.getPatientId()
        );

        patient.setName(
                updatedPatient.getName()
        );

        patient.setAge(
                updatedPatient.getAge()
        );

        patient.setGender(
                updatedPatient.getGender()
        );

        patient.setPhoneNumber(
                updatedPatient.getPhoneNumber()
        );

        patient.setEmail(
                updatedPatient.getEmail()
        );

        patient.setAddress(
                updatedPatient.getAddress()
        );

        patient.setBloodGroup(
                updatedPatient.getBloodGroup()
        );

        patient.setDateOfBirth(
                updatedPatient.getDateOfBirth()
        );

        patient.setEmergencyContact(
                updatedPatient.getEmergencyContact()
        );

        return patientRepository.save(patient);
    }
    public List<Patient> searchPatients(
            String name) {

        return patientRepository
                .findByNameContainingIgnoreCase(
                        name
                );
    }
}