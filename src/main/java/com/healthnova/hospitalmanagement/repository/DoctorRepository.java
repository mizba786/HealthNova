package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    Doctor findByDoctorId(String doctorId);

    Doctor findByEmail(String email);

    List<Doctor> findByNameContainingIgnoreCase(String name);

    List<Doctor> findBySpecializationContainingIgnoreCase(String specialization);

    List<Doctor> findByDepartment(String department);

    List<Doctor> findByAvailability(String availability);

    long countByGender(String gender);

    long countByAvailability(String availability);

    long countByDepartment(String department);

    long countByCreatedAtBetween(
            LocalDateTime start,
            LocalDateTime end
    );
    List<Doctor> findByDepartmentAndAvailability(
            String department,
            String availability
    );
    List<Doctor> findByDepartmentAndActiveTrueAndAvailability(
            String department,
            String availability
    );
}