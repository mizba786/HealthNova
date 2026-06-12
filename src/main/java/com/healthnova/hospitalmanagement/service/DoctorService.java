package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.entity.Doctor;
import com.healthnova.hospitalmanagement.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    // ADD DOCTOR
    public Doctor addDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    // GET ALL DOCTORS
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    // GET DOCTOR BY ID
    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Doctor Not Found"));
    }

    // UPDATE DOCTOR
    public Doctor updateDoctor(Long id, Doctor doctor) {

        Doctor existingDoctor =
                doctorRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Doctor Not Found"));

        existingDoctor.setDoctorName(doctor.getDoctorName());
        existingDoctor.setDepartment(doctor.getDepartment());
        existingDoctor.setSpecialization(doctor.getSpecialization());
        existingDoctor.setQualification(doctor.getQualification());
        existingDoctor.setExperience(doctor.getExperience());
        existingDoctor.setPhoneNumber(doctor.getPhoneNumber());
        existingDoctor.setEmail(doctor.getEmail());
        existingDoctor.setConsultationFee(doctor.getConsultationFee());
        existingDoctor.setGender(doctor.getGender());
        existingDoctor.setAddress(doctor.getAddress());
        existingDoctor.setSchedule(doctor.getSchedule());
        existingDoctor.setStatus(doctor.getStatus());

        return doctorRepository.save(existingDoctor);
    }

    // DELETE DOCTOR
    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }
}