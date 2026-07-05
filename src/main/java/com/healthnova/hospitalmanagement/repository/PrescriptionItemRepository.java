package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.PrescriptionItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrescriptionItemRepository
        extends JpaRepository<PrescriptionItem, Long> {

    List<PrescriptionItem> findByPrescriptionId(
            String prescriptionId
    );
    PrescriptionItem findByPrescriptionIdAndMedicineId(
            String prescriptionId,
            String medicineId
    );
}