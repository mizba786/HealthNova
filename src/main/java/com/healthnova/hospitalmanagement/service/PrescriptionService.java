package com.healthnova.hospitalmanagement.service;
import com.healthnova.hospitalmanagement.dto.PharmacyDashboardResponse;
import com.healthnova.hospitalmanagement.entity.Medicine;
import com.healthnova.hospitalmanagement.entity.Prescription;
import com.healthnova.hospitalmanagement.entity.PrescriptionItem;
import com.healthnova.hospitalmanagement.entity.User;
import com.healthnova.hospitalmanagement.repository.MedicineRepository;
import com.healthnova.hospitalmanagement.repository.PrescriptionItemRepository;
import com.healthnova.hospitalmanagement.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.healthnova.hospitalmanagement.dto.PharmacyStatisticsResponse;
import java.time.LocalDateTime;
import java.util.List;
import com.healthnova.hospitalmanagement.entity.Appointment;
import com.healthnova.hospitalmanagement.repository.AppointmentRepository;
import com.healthnova.hospitalmanagement.dto.CreatePrescriptionRequest;
import com.healthnova.hospitalmanagement.entity.MedicalNote;
import com.healthnova.hospitalmanagement.repository.MedicalNoteRepository;
import com.healthnova.hospitalmanagement.dto.AddMedicineRequest;
@Service
public class PrescriptionService {
    @Autowired
    private AppointmentRepository appointmentRepository;
    @Autowired
    private PrescriptionRepository prescriptionRepository;
    @Autowired
    private MedicalNoteRepository medicalNoteRepository;
    @Autowired
    private PrescriptionItemRepository prescriptionItemRepository;

    @Autowired
    private MedicineRepository medicineRepository;

    @Autowired
    private UserService userService;

    // Create Prescription
    public Prescription createPrescription(
            CreatePrescriptionRequest request) {

        Appointment appointment =
                appointmentRepository.findByAppointmentId(
                        request.getAppointmentId()
                );

        if (appointment == null) {

            throw new RuntimeException(
                    "Appointment Not Found"
            );
        }

        if (!"COMPLETED".equals(
                appointment.getStatus())) {

            throw new RuntimeException(
                    "Prescription Can Be Created Only After Appointment Is Completed"
            );
        }

        MedicalNote medicalNote =
                medicalNoteRepository.findByAppointmentId(
                        request.getAppointmentId()
                );

        if (medicalNote == null) {

            throw new RuntimeException(
                    "Create Medical Note Before Prescription"
            );
        }

        Prescription existingPrescription =
                prescriptionRepository.findByAppointmentId(
                        request.getAppointmentId()
                );

        if (existingPrescription != null) {

            throw new RuntimeException(
                    "Prescription Already Exists"
            );
        }

        Prescription prescription =
                new Prescription();

        long count =
                prescriptionRepository.count();

        prescription.setPrescriptionId(
                "PRES" + String.format("%04d",
                        count + 1)
        );

        prescription.setAppointmentId(
                appointment.getAppointmentId()
        );

        prescription.setPatientId(
                appointment.getPatientId()
        );

        prescription.setPatientName(
                appointment.getPatientName()
        );

        prescription.setDoctorName(
                appointment.getDoctorName()
        );

        prescription.setStatus(
                "PENDING"
        );

        return prescriptionRepository.save(
                prescription
        );
    }
    // Add Medicine To Prescription
    public PrescriptionItem addMedicine(
            AddMedicineRequest request) {

        Prescription prescription =
                prescriptionRepository.findByPrescriptionId(
                        request.getPrescriptionId()
                );

        if (prescription == null) {

            throw new RuntimeException(
                    "Prescription Not Found"
            );
        }

        if ("DISPENSED".equals(
                prescription.getStatus())) {

            throw new RuntimeException(
                    "Cannot Add Medicine To Dispensed Prescription"
            );
        }

// <-- PASTE HERE

        PrescriptionItem existingItem =
                prescriptionItemRepository
                        .findByPrescriptionIdAndMedicineId(
                                request.getPrescriptionId(),
                                request.getMedicineId()
                        );

        if (existingItem != null) {

            throw new RuntimeException(
                    "Medicine Already Added"
            );
        }

// Continue with your existing code

        Medicine medicine =
                medicineRepository.findByMedicineId(
                        request.getMedicineId()
                );

        if (medicine == null) {
            throw new RuntimeException(
                    "Medicine Not Found"
            );
        }

        if (!"ACTIVE".equals(
                medicine.getStatus())) {

            throw new RuntimeException(
                    "Medicine Is Not Available"
            );
        }

        if (request.getQuantity() <= 0) {

            throw new RuntimeException(
                    "Invalid Quantity"
            );
        }

        if (request.getQuantity() > medicine.getStockQuantity()) {

            throw new RuntimeException(
                    "Requested Quantity Exceeds Available Stock"
            );
        }
        if (medicine == null) {

            throw new RuntimeException(
                    "Medicine Not Found"
            );
        }
        if (!"ACTIVE".equals(
                medicine.getStatus())) {

            throw new RuntimeException(
                    "Medicine Is Not Available"
            );
        }
        if (request.getQuantity() <= 0) {

            throw new RuntimeException(
                    "Invalid Quantity"
            );
        }
        PrescriptionItem item =
                new PrescriptionItem();

        item.setPrescriptionId(
                request.getPrescriptionId()
        );

        item.setMedicineId(
                request.getMedicineId()
        );

        item.setQuantity(
                request.getQuantity()
        );

        item.setMedicineName(
                medicine.getMedicineName()
        );

        item.setPrice(
                medicine.getPrice()
        );

        return prescriptionItemRepository.save(
                item
        );
    }
    // View All Prescriptions
    public List<Prescription> getAllPrescriptions() {

        return prescriptionRepository.findAll();
    }

    // View Single Prescription
    public Prescription getPrescription(
            String prescriptionId) {

        Prescription prescription =
                prescriptionRepository.findByPrescriptionId(
                        prescriptionId
                );

        if (prescription == null) {
            throw new RuntimeException(
                    "Prescription Not Found"
            );
        }

        return prescription;
    }

    // View Medicines Of Prescription
    public List<PrescriptionItem> getPrescriptionItems(
            String prescriptionId) {

        return prescriptionItemRepository
                .findByPrescriptionId(
                        prescriptionId
                );
    }

    // Pending Prescriptions
    public List<Prescription> getPendingPrescriptions() {

        return prescriptionRepository.findByStatus(
                "PENDING"
        );
    }

    // Dispense Prescription
    public Prescription dispensePrescription(
            String prescriptionId) {

        Prescription prescription =
                prescriptionRepository.findByPrescriptionId(
                        prescriptionId
                );

        if (prescription == null) {
            throw new RuntimeException(
                    "Prescription Not Found"
            );
        }

        if ("DISPENSED".equals(
                prescription.getStatus())) {

            throw new RuntimeException(
                    "Prescription Already Dispensed"
            );
        }
        if ("CANCELLED".equals(
                prescription.getStatus())) {

            throw new RuntimeException(
                    "Prescription Cancelled"
            );
        }
        List<PrescriptionItem> items =
                prescriptionItemRepository
                        .findByPrescriptionId(
                                prescriptionId
                        );
        if (items.isEmpty()) {

            throw new RuntimeException(
                    "Add Medicines Before Dispensing Prescription"
            );
        }

        for (PrescriptionItem item : items) {

            Medicine medicine =
                    medicineRepository.findByMedicineId(
                            item.getMedicineId()
                    );

            if (medicine == null) {
                throw new RuntimeException(
                        "Medicine Not Found : "
                                + item.getMedicineId()
                );
            }

            if (medicine.getStockQuantity()
                    < item.getQuantity()) {

                throw new RuntimeException(
                        medicine.getMedicineName()
                                + " Out Of Stock"
                );
            }

            medicine.setStockQuantity(
                    medicine.getStockQuantity()
                            - item.getQuantity()
            );

            if (medicine.getStockQuantity() <= 0) {

                medicine.setStatus(
                        "OUT_OF_STOCK"
                );
            }

            medicineRepository.save(medicine);
        }

        User loggedInUser =
                userService.getLoggedInUser();

        prescription.setStatus("DISPENSED");

        prescription.setDispensedBy(
                loggedInUser.getName()
        );

        prescription.setDispensedAt(
                LocalDateTime.now()
        );

        return prescriptionRepository.save(
                prescription
        );
    }
    // Dispensed Prescriptions
    public List<Prescription> getDispensedPrescriptions() {

        return prescriptionRepository.findByStatus(
                "DISPENSED"
        );
    }
    // My Dispensed Prescriptions
    public List<Prescription> getMyDispensedPrescriptions() {

        User loggedInUser =
                userService.getLoggedInUser();

        return prescriptionRepository.findByDispensedBy(
                loggedInUser.getName()
        );
    }
    public PharmacyDashboardResponse getDashboard() {

        PharmacyDashboardResponse dashboard =
                new PharmacyDashboardResponse();

        dashboard.setTotalMedicines(
                medicineRepository.count()
        );

        dashboard.setAvailableMedicines(
                medicineRepository.findByStatus(
                        "ACTIVE"
                ).size()
        );
        dashboard.setOutOfStockMedicines(
                medicineRepository.findByStockQuantity(0).size()
        );


        dashboard.setLowStockMedicines(
                medicineRepository.findByStockQuantityLessThan(
                        20
                ).size()
        );

        dashboard.setPendingPrescriptions(
                prescriptionRepository.findByStatus(
                        "PENDING"
                ).size()
        );

        dashboard.setDispensedPrescriptions(
                prescriptionRepository.findByStatus(
                        "DISPENSED"
                ).size()
        );

        return dashboard;
    }
    public PharmacyStatisticsResponse getMyStatistics() {

        User loggedInUser =
                userService.getLoggedInUser();

        PharmacyStatisticsResponse response =
                new PharmacyStatisticsResponse();

        response.setMyDispensedPrescriptions(
                prescriptionRepository.findByDispensedBy(
                        loggedInUser.getName()
                ).size()
        );

        response.setPendingPrescriptions(
                prescriptionRepository.findByStatus(
                        "PENDING"
                ).size()
        );

        response.setTotalMedicines(
                medicineRepository.count()
        );

        response.setLowStockMedicines(
                medicineRepository
                        .findByStockQuantityLessThan(20)
                        .size()
        );

        return response;
    }
}