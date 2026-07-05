package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MedicineRepository
        extends JpaRepository<Medicine, Long> {

    Medicine findByMedicineId(String medicineId);

    Medicine findByMedicineName(String medicineName);

    List<Medicine> findByMedicineNameContainingIgnoreCase(
            String medicineName
    );

    boolean existsByMedicineName(String medicineName);
    List<Medicine> findByStatus(String status);
    boolean existsByMedicineNameIgnoreCase(String medicineName);
    List<Medicine> findByStockQuantityLessThan(Integer stockQuantity);
    List<Medicine> findByStockQuantity(Integer stockQuantity);
}