package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.Pharmacist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PharmacistRepository
        extends JpaRepository<Pharmacist, Long> {

    Pharmacist findByPharmacistId(
            String pharmacistId
    );

    Pharmacist findByEmail(
            String email
    );
}