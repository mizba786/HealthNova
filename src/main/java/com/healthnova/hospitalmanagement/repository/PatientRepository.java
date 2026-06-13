package com.healthnova.hospitalmanagement.repository;
import java.util.List;
import com.healthnova.hospitalmanagement.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PatientRepository
        extends JpaRepository<Patient, Long> {

    List<Patient> findByNameContainingIgnoreCase(
            String name
    );
}