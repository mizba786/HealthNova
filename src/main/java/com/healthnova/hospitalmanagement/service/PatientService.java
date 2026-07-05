package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.dto.PatientProfileResponse;
import com.healthnova.hospitalmanagement.entity.*;
import com.healthnova.hospitalmanagement.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @Autowired
    private PrescriptionItemRepository prescriptionItemRepository;

    @Autowired
    private MedicalNoteRepository medicalNoteRepository;

    @Autowired
    private LabRequestRepository labRequestRepository;

    @Autowired
    private LabReportRepository labReportRepository;

    @Autowired
    private BillingRepository billingRepository;

    // ADD PATIENT
    public Patient addPatient(Patient patient) {

        Patient existingPatient =
                patientRepository.findByPhoneNumber(
                        patient.getPhoneNumber()
                );

        if (existingPatient != null) {

            throw new RuntimeException(
                    "Patient already exists with this phone number."
            );
        }

        long count =
                patientRepository.count();

        String patientId =
                "PAT" + String.format(
                        "%04d",
                        count + 1
                );

        patient.setPatientId(
                patientId
        );

        patient.setRegisteredAt(
                LocalDateTime.now()
        );

        return patientRepository.save(
                patient
        );
    }

    // GET ALL PATIENTS
    public List<Patient> getAllPatients() {

        return patientRepository.findAll();
    }

    // GET PATIENT BY PATIENT ID
    // GET PATIENT BY PATIENT ID
    public Patient getPatientByPatientId(
            String patientId) {

        Patient patient =
                patientRepository.findByPatientId(
                        patientId
                );

        if (patient == null) {

            throw new RuntimeException(
                    "Patient Not Found"
            );
        }

        return patient;
    }

    // UPDATE PATIENT
    public Patient updatePatient(
            String patientId,
            Patient patient) {

        Patient existingPatient =
                patientRepository.findByPatientId(
                        patientId
                );

        if (existingPatient == null) {

            throw new RuntimeException(
                    "Patient Not Found"
            );
        }

        existingPatient.setName(
                patient.getName()
        );

        existingPatient.setAge(
                patient.getAge()
        );

        existingPatient.setGender(
                patient.getGender()
        );

        Patient phoneExists =
                patientRepository.findByPhoneNumber(
                        patient.getPhoneNumber()
                );

        if (phoneExists != null &&
                !phoneExists.getPatientId().equals(
                        patientId
                )) {

            throw new RuntimeException(
                    "Phone Number Already Exists"
            );
        }

        existingPatient.setPhoneNumber(
                patient.getPhoneNumber()
        );

        existingPatient.setAddress(
                patient.getAddress()
        );

        existingPatient.setBloodGroup(
                patient.getBloodGroup()
        );

        existingPatient.setEmergencyContact(
                patient.getEmergencyContact()
        );

        return patientRepository.save(
                existingPatient
        );
    }

    // DELETE PATIENT
    public void deletePatient(
            String patientId) {

        Patient patient =
                patientRepository.findByPatientId(
                        patientId
                );

        if (patient == null) {

            throw new RuntimeException(
                    "Patient Not Found"
            );
        }

        patientRepository.delete(
                patient
        );
    }

    // COMPLETE PATIENT PROFILE
    public PatientProfileResponse getPatientProfile(
            String patientId) {

        Patient patient =
                patientRepository.findByPatientId(
                        patientId
                );

        if (patient == null) {

            throw new RuntimeException(
                    "Patient Not Found"
            );
        }

        List<Appointment> appointments =
                appointmentRepository.findByPatientId(
                        patientId
                );

        List<MedicalNote> medicalNotes =
                medicalNoteRepository.findByPatientId(
                        patientId
                );

        List<Prescription> prescriptions =
                prescriptionRepository.findByPatientId(
                        patientId
                );

        List<PrescriptionItem> prescriptionItems =
                new ArrayList<>();

        for (Prescription prescription : prescriptions) {

            prescriptionItems.addAll(
                    prescriptionItemRepository
                            .findByPrescriptionId(
                                    prescription.getPrescriptionId()
                            )
            );
        }

        List<LabRequest> labRequests =
                labRequestRepository.findByPatientId(
                        patientId
                );

        List<LabReport> labReports =
                labReportRepository.findByPatientId(
                        patientId
                );

        List<Billing> bills =
                billingRepository.findByPatientId(
                        patientId
                );

        return new PatientProfileResponse(
                patient,
                appointments,
                medicalNotes,
                prescriptions,
                prescriptionItems,
                labRequests,
                labReports,
                bills
        );
    }

    // SEARCH PATIENT BY NAME
    public List<Patient> searchPatientByName(
            String name) {

        return patientRepository
                .findByNameContainingIgnoreCase(
                        name
                );
    }

    // SEARCH PATIENT BY ID
    public Patient searchPatientById(
            String patientId) {

        return patientRepository.findByPatientId(
                patientId
        );
    }
}