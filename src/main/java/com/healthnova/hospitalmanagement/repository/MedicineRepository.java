package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface MedicineRepository
        extends JpaRepository<Medicine, Long> {

    List<Medicine> findByMedicineNameContainingIgnoreCase(String medicineName);

    long countByQuantityGreaterThan(int quantity);

    long countByQuantityLessThanEqual(int quantity);

    long countByExpiryDateBefore(LocalDate date);
}