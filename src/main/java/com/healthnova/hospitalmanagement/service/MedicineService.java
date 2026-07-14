package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.entity.Medicine;
import com.healthnova.hospitalmanagement.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicineService {

    @Autowired
    private MedicineRepository medicineRepository;

    private static final int LOW_STOCK_LIMIT = 20;

    // Add Medicine
    public Medicine addMedicine(Medicine medicine) {

        if (medicineRepository.findByMedicineNameContainingIgnoreCase(
                medicine.getMedicineName()).size() > 0) {

            throw new RuntimeException(
                    "Medicine Already Exists"
            );
        }

        long count = medicineRepository.count();

        String medicineId =
                "MED" + String.format("%04d", count + 1);

        medicine.setMedicineId(medicineId);

        if (medicine.getStockQuantity() <= 0) {

            medicine.setStatus("OUT_OF_STOCK");

        } else {

            medicine.setStatus("AVAILABLE");
        }

        return medicineRepository.save(medicine);
    }

    // View All Medicines
    public List<Medicine> getAllMedicines() {

        return medicineRepository.findAll();
    }

    // View Single Medicine
    public Medicine getMedicine(String medicineId) {

        Medicine medicine =
                medicineRepository.findByMedicineId(
                        medicineId
                );

        if (medicine == null) {
            throw new RuntimeException(
                    "Medicine Not Found"
            );
        }

        return medicine;
    }

    // Update Medicine
    public Medicine updateMedicine(
            String medicineId,
            Medicine updatedMedicine) {

        Medicine medicine =
                medicineRepository.findByMedicineId(
                        medicineId
                );

        if (medicine == null) {
            throw new RuntimeException(
                    "Medicine Not Found"
            );
        }

        medicine.setMedicineName(
                updatedMedicine.getMedicineName()
        );

        medicine.setCategory(
                updatedMedicine.getCategory()
        );

        medicine.setManufacturer(
                updatedMedicine.getManufacturer()
        );

        medicine.setPrice(
                updatedMedicine.getPrice()
        );

        medicine.setStockQuantity(
                updatedMedicine.getStockQuantity()
        );



        if (medicine.getStockQuantity() <= 0) {

            medicine.setStatus("OUT_OF_STOCK");

        } else {

            medicine.setStatus("AVAILABLE");
        }

        return medicineRepository.save(medicine);
    }

    // Search Medicine
    public List<Medicine> searchMedicine(
            String medicineName) {

        return medicineRepository
                .findByMedicineNameContainingIgnoreCase(
                        medicineName
                );
    }

    // Low Stock Medicines
    public List<Medicine> getLowStockMedicines() {

        return medicineRepository
                .findByStockQuantityLessThan(
                        LOW_STOCK_LIMIT
                );
    }

}