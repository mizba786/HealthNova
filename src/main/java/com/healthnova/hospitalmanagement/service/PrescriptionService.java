package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.entity.Prescription;
import com.healthnova.hospitalmanagement.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import com.healthnova.hospitalmanagement.dto.PrescriptionDashboardResponse;
import java.time.LocalDate;

@Service
public class PrescriptionService {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    public Prescription savePrescription(
            Prescription prescription) {

        return prescriptionRepository.save(prescription);
    }

    public List<Prescription> getAllPrescriptions() {

        return prescriptionRepository.findAll();
    }

    public Prescription getPrescriptionById(
            Long id) {

        return prescriptionRepository
                .findById(id)
                .orElse(null);
    }

    public Prescription updatePrescription(
            Long id,
            Prescription prescription) {

        Prescription existingPrescription =
                prescriptionRepository
                        .findById(id)
                        .orElse(null);

        if (existingPrescription == null) {
            return null;
        }

        existingPrescription.setPrescriptionId(
                prescription.getPrescriptionId());

        existingPrescription.setPatientId(
                prescription.getPatientId());

        existingPrescription.setPatientName(
                prescription.getPatientName());

        existingPrescription.setDoctorId(
                prescription.getDoctorId());

        existingPrescription.setDoctorName(
                prescription.getDoctorName());

        existingPrescription.setDiagnosis(
                prescription.getDiagnosis());

        existingPrescription.setMedicines(
                prescription.getMedicines());

        existingPrescription.setDosage(
                prescription.getDosage());

        existingPrescription.setInstructions(
                prescription.getInstructions());

        existingPrescription.setPrescriptionDate(
                prescription.getPrescriptionDate());

        return prescriptionRepository
                .save(existingPrescription);
    }

    public void deletePrescription(
            Long id) {

        prescriptionRepository.deleteById(id);
    }

    public List<Prescription> searchByPatientName(
            String patientName) {

        return prescriptionRepository
                .findByPatientNameContainingIgnoreCase(
                        patientName);
    }

    public List<Prescription> searchByDoctorName(
            String doctorName) {

        return prescriptionRepository
                .findByDoctorNameContainingIgnoreCase(
                        doctorName);
    }

    public List<Prescription> searchByPrescriptionId(
            String prescriptionId) {

        return prescriptionRepository
                .findByPrescriptionIdContainingIgnoreCase(
                        prescriptionId);
    }
    public PrescriptionDashboardResponse getDashboardData() {

        PrescriptionDashboardResponse response =
                new PrescriptionDashboardResponse();

        response.setTotalPrescriptions(
                prescriptionRepository.count());

        response.setTodayPrescriptions(
                prescriptionRepository.countByPrescriptionDate(
                        LocalDate.now()));

        return response;
    }
}