package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface DoctorRepository
        extends JpaRepository<Doctor, Long> {

    List<Doctor> findByNameContainingIgnoreCase(
            String name
    );

    long countByGender(String gender);

    long countByAvailability(String availability);

    long countByDepartment(String department);

    long countByCreatedAtBetween(
            LocalDateTime start,
            LocalDateTime end
    );
}