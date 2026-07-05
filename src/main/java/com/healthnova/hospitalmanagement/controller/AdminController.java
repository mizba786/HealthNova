package com.healthnova.hospitalmanagement.controller;
import com.healthnova.hospitalmanagement.dto.UpdateStatusRequest;
import com.healthnova.hospitalmanagement.dto.CreateDoctorRequest;
import com.healthnova.hospitalmanagement.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import com.healthnova.hospitalmanagement.dto.UpdateDoctorAvailabilityRequest;
import com.healthnova.hospitalmanagement.dto.CreateBillingStaffRequest;
import com.healthnova.hospitalmanagement.entity.BillingStaff;
import com.healthnova.hospitalmanagement.dto.CreateDepartmentRequest;
import com.healthnova.hospitalmanagement.repository.BillingStaffRepository;
import org.springframework.web.bind.annotation.*;
import com.healthnova.hospitalmanagement.dto.CreateReceptionistRequest;
import com.healthnova.hospitalmanagement.dto.CreateLabTechnicianRequest;
import com.healthnova.hospitalmanagement.entity.LabTechnician;
import com.healthnova.hospitalmanagement.repository.LabTechnicianRepository;
import com.healthnova.hospitalmanagement.dto.CreatePharmacistRequest;
import com.healthnova.hospitalmanagement.entity.Pharmacist;
import com.healthnova.hospitalmanagement.repository.PharmacistRepository;
import com.healthnova.hospitalmanagement.dto.CreateMedicineRequest;
import com.healthnova.hospitalmanagement.dto.CreateLabTestMasterRequest;
@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
public class AdminController {
    @Autowired
    private LabTechnicianRepository
            labTechnicianRepository;

    @Autowired
    private BillingStaffRepository billingStaffRepository;
    @Autowired
    private AdminService adminService;
    @Autowired
    private PharmacistRepository pharmacistRepository;

    // Create Doctor
    @PostMapping("/doctors")
    public ResponseEntity<?> createDoctor(
            @RequestBody CreateDoctorRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.createDoctor(request)
            );

        } catch (Exception e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }
    // View All Doctors
    @GetMapping("/doctors")
    public ResponseEntity<?> getAllDoctors() {

        return ResponseEntity.ok(
                adminService.getAllDoctors()
        );
    }
    // View Single Doctor
    @GetMapping("/doctors/{doctorId}")
    public ResponseEntity<?> getDoctor(
            @PathVariable String doctorId) {

        try {

            return ResponseEntity.ok(
                    adminService.getDoctor(
                            doctorId
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    // Update Doctor
    @PutMapping("/doctors/{doctorId}")
    public ResponseEntity<?> updateDoctor(
            @PathVariable String doctorId,
            @RequestBody CreateDoctorRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.updateDoctor(
                            doctorId,
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PutMapping("/doctors/{doctorId}/status")
    public ResponseEntity<?> updateDoctorStatus(
            @PathVariable String doctorId,
            @RequestBody UpdateStatusRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.updateDoctorStatus(
                            doctorId,
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PostMapping("/receptionists")
    public ResponseEntity<?> createReceptionist(
            @RequestBody CreateReceptionistRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.createReceptionist(request)
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    // View All Receptionists
    @GetMapping("/receptionists")
    public ResponseEntity<?> getAllReceptionists() {

        return ResponseEntity.ok(
                adminService.getAllReceptionists()
        );
    }
    @GetMapping("/receptionists/{id}")
    public ResponseEntity<?> getReceptionist(
            @PathVariable Long id) {

        try {

            return ResponseEntity.ok(
                    adminService.getReceptionist(id)
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PutMapping("/receptionists/{id}")
    public ResponseEntity<?> updateReceptionist(
            @PathVariable Long id,
            @RequestBody CreateReceptionistRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.updateReceptionist(
                            id,
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PutMapping("/receptionists/{id}/status")
    public ResponseEntity<?> updateReceptionistStatus(
            @PathVariable Long id,
            @RequestBody UpdateStatusRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.updateReceptionistStatus(
                            id,
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PostMapping("/lab-technicians")
    public ResponseEntity<?> createLabTechnician(
            @RequestBody CreateLabTechnicianRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.createLabTechnician(
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    // View All Lab Technicians
    @GetMapping("/lab-technicians")
    public ResponseEntity<?> getAllLabTechnicians() {

        return ResponseEntity.ok(
                adminService.getAllLabTechnicians()
        );
    }
    // View Single Lab Technician
    @GetMapping("/lab-technicians/{technicianId}")
    public ResponseEntity<?> getLabTechnician(
            @PathVariable String technicianId) {

        try {

            return ResponseEntity.ok(
                    adminService.getLabTechnician(
                            technicianId
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    // Update Lab Technician
    @PutMapping("/lab-technicians/{technicianId}")
    public ResponseEntity<?> updateLabTechnician(
            @PathVariable String technicianId,
            @RequestBody CreateLabTechnicianRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.updateLabTechnician(
                            technicianId,
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    // Activate / Deactivate Lab Technician
    @PutMapping("/lab-technicians/{technicianId}/status")
    public ResponseEntity<?> updateLabTechnicianStatus(
            @PathVariable String technicianId,
            @RequestBody UpdateStatusRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.updateLabTechnicianStatus(
                            technicianId,
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PostMapping("/pharmacists")
    public ResponseEntity<?> createPharmacist(
            @RequestBody CreatePharmacistRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.createPharmacist(
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    // View All Pharmacists
    @GetMapping("/pharmacists")
    public ResponseEntity<?> getAllPharmacists() {

        return ResponseEntity.ok(
                adminService.getAllPharmacists()
        );
    }
    // View Single Pharmacist
    @GetMapping("/pharmacists/{pharmacistId}")
    public ResponseEntity<?> getPharmacist(
            @PathVariable String pharmacistId) {

        try {

            return ResponseEntity.ok(
                    adminService.getPharmacist(
                            pharmacistId
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    // Update Pharmacist
    @PutMapping("/pharmacists/{pharmacistId}")
    public ResponseEntity<?> updatePharmacist(
            @PathVariable String pharmacistId,
            @RequestBody CreatePharmacistRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.updatePharmacist(
                            pharmacistId,
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    // Activate / Deactivate Pharmacist
    @PutMapping("/pharmacists/{pharmacistId}/status")
    public ResponseEntity<?> updatePharmacistStatus(
            @PathVariable String pharmacistId,
            @RequestBody UpdateStatusRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.updatePharmacistStatus(
                            pharmacistId,
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PostMapping("/billing-staff")
    public ResponseEntity<?> createBillingStaff(
            @RequestBody CreateBillingStaffRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.createBillingStaff(request)
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    // View All Billing Staff
    @GetMapping("/billing-staff")
    public ResponseEntity<?> getAllBillingStaff() {

        return ResponseEntity.ok(
                adminService.getAllBillingStaff()
        );
    }
    // View Single Billing Staff
    @GetMapping("/billing-staff/{staffId}")
    public ResponseEntity<?> getBillingStaff(
            @PathVariable String staffId) {

        try {

            return ResponseEntity.ok(
                    adminService.getBillingStaff(
                            staffId
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    // Update Billing Staff
    @PutMapping("/billing-staff/{staffId}")
    public ResponseEntity<?> updateBillingStaff(
            @PathVariable String staffId,
            @RequestBody CreateBillingStaffRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.updateBillingStaff(
                            staffId,
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    // Activate / Deactivate Billing Staff
    @PutMapping("/billing-staff/{staffId}/status")
    public ResponseEntity<?> updateBillingStaffStatus(
            @PathVariable String staffId,
            @RequestBody UpdateStatusRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.updateBillingStaffStatus(
                            staffId,
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PostMapping("/medicines")
    public ResponseEntity<?> createMedicine(
            @RequestBody CreateMedicineRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.createMedicine(
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @GetMapping("/medicines")
    public ResponseEntity<?> getAllMedicines() {

        return ResponseEntity.ok(
                adminService.getAllMedicines()
        );
    }
    @GetMapping("/medicines/{medicineId}")
    public ResponseEntity<?> getMedicine(
            @PathVariable String medicineId) {

        try {

            return ResponseEntity.ok(
                    adminService.getMedicine(
                            medicineId
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PutMapping("/medicines/{medicineId}")
    public ResponseEntity<?> updateMedicine(
            @PathVariable String medicineId,
            @RequestBody CreateMedicineRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.updateMedicine(
                            medicineId,
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PutMapping("/medicines/{medicineId}/status")
    public ResponseEntity<?> updateMedicineStatus(
            @PathVariable String medicineId,
            @RequestBody UpdateStatusRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.updateMedicineStatus(
                            medicineId,
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PostMapping("/lab-tests")
    public ResponseEntity<?> createLabTest(
            @RequestBody CreateLabTestMasterRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.createLabTest(
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @GetMapping("/lab-tests")
    public ResponseEntity<?> getAllLabTests() {

        return ResponseEntity.ok(
                adminService.getAllLabTests()
        );
    }
    @GetMapping("/lab-tests/{labTestId}")
    public ResponseEntity<?> getLabTest(
            @PathVariable String labTestId) {

        try {

            return ResponseEntity.ok(
                    adminService.getLabTest(
                            labTestId
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PutMapping("/lab-tests/{labTestId}")
    public ResponseEntity<?> updateLabTest(
            @PathVariable String labTestId,
            @RequestBody CreateLabTestMasterRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.updateLabTest(
                            labTestId,
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PutMapping("/lab-tests/{labTestId}/status")
    public ResponseEntity<?> updateLabTestStatus(
            @PathVariable String labTestId,
            @RequestBody UpdateStatusRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.updateLabTestStatus(
                            labTestId,
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PostMapping("/departments")
    public ResponseEntity<?> createDepartment(
            @RequestBody CreateDepartmentRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.createDepartment(request)
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @GetMapping("/departments")
    public ResponseEntity<?> getAllDepartments() {

        return ResponseEntity.ok(
                adminService.getAllDepartments()
        );
    }
    @GetMapping("/departments/{departmentId}")
    public ResponseEntity<?> getDepartment(
            @PathVariable String departmentId) {

        try {

            return ResponseEntity.ok(
                    adminService.getDepartment(
                            departmentId
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PutMapping("/departments/{departmentId}")
    public ResponseEntity<?> updateDepartment(
            @PathVariable String departmentId,
            @RequestBody CreateDepartmentRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.updateDepartment(
                            departmentId,
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PutMapping("/departments/{departmentId}/status")
    public ResponseEntity<?> updateDepartmentStatus(
            @PathVariable String departmentId,
            @RequestBody UpdateStatusRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.updateDepartmentStatus(
                            departmentId,
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboard() {

        return ResponseEntity.ok(
                adminService.getDashboard()
        );
    }
    @PutMapping("/doctors/{doctorId}/availability")
    public ResponseEntity<?> updateDoctorAvailability(
            @PathVariable String doctorId,
            @RequestBody UpdateDoctorAvailabilityRequest request) {

        try {

            return ResponseEntity.ok(
                    adminService.updateDoctorAvailability(
                            doctorId,
                            request
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
}