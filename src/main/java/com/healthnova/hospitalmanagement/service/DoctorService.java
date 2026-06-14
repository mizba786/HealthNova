package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.entity.Doctor;
import com.healthnova.hospitalmanagement.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public Doctor addDoctor(Doctor doctor) {

        doctor.setCreatedAt(
                LocalDateTime.now()
        );

        return doctorRepository.save(doctor);
    }

    public List<Doctor> getAllDoctors() {

        return doctorRepository.findAll();
    }

    public Doctor getDoctorById(Long id) {

        return doctorRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Doctor Not Found"
                        ));
    }

    public Doctor updateDoctor(
            Long id,
            Doctor updatedDoctor) {

        Doctor doctor =
                doctorRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Doctor Not Found"
                                ));

        doctor.setDoctorId(
                updatedDoctor.getDoctorId()
        );

        doctor.setName(
                updatedDoctor.getName()
        );

        doctor.setSpecialization(
                updatedDoctor.getSpecialization()
        );

        doctor.setQualification(
                updatedDoctor.getQualification()
        );

        doctor.setExperience(
                updatedDoctor.getExperience()
        );

        doctor.setGender(
                updatedDoctor.getGender()
        );

        doctor.setPhoneNumber(
                updatedDoctor.getPhoneNumber()
        );

        doctor.setEmail(
                updatedDoctor.getEmail()
        );

        doctor.setDepartment(
                updatedDoctor.getDepartment()
        );

        doctor.setConsultationFee(
                updatedDoctor.getConsultationFee()
        );

        doctor.setAvailability(
                updatedDoctor.getAvailability()
        );

        doctor.setAddress(
                updatedDoctor.getAddress()
        );

        return doctorRepository.save(doctor);
    }

    public String deleteDoctor(Long id) {

        doctorRepository.deleteById(id);

        return "Doctor Deleted Successfully";
    }

    public List<Doctor> searchDoctor(
            String name) {

        return doctorRepository
                .findByNameContainingIgnoreCase(
                        name
                );
    }
}