package com.healthnova.hospitalmanagement.service;
import java.util.List;
import com.healthnova.hospitalmanagement.dto.UpdateDoctorAvailabilityRequest;
import com.healthnova.hospitalmanagement.repository.AppointmentRepository;
import com.healthnova.hospitalmanagement.repository.LabRequestRepository;
import com.healthnova.hospitalmanagement.repository.PatientRepository;
import com.healthnova.hospitalmanagement.dto.CreateMedicineRequest;
import com.healthnova.hospitalmanagement.dto.CreateBillingStaffRequest;
import com.healthnova.hospitalmanagement.entity.BillingStaff;
import com.healthnova.hospitalmanagement.repository.BillingStaffRepository;
import com.healthnova.hospitalmanagement.dto.CreatePharmacistRequest;
import com.healthnova.hospitalmanagement.entity.Pharmacist;
import com.healthnova.hospitalmanagement.repository.PharmacistRepository;
import com.healthnova.hospitalmanagement.dto.CreateReceptionistRequest;
import com.healthnova.hospitalmanagement.dto.CreateDoctorRequest;
import com.healthnova.hospitalmanagement.entity.Doctor;
import com.healthnova.hospitalmanagement.entity.User;
import com.healthnova.hospitalmanagement.repository.DoctorRepository;
import com.healthnova.hospitalmanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.healthnova.hospitalmanagement.dto.UpdateStatusRequest;
import com.healthnova.hospitalmanagement.dto.CreateLabTechnicianRequest;
import com.healthnova.hospitalmanagement.entity.LabTechnician;
import com.healthnova.hospitalmanagement.repository.LabTechnicianRepository;
import com.healthnova.hospitalmanagement.repository.MedicineRepository;
import com.healthnova.hospitalmanagement.dto.CreateMedicineRequest;
import com.healthnova.hospitalmanagement.repository.MedicineRepository;
import com.healthnova.hospitalmanagement.entity.Medicine;
import com.healthnova.hospitalmanagement.dto.CreateLabTestMasterRequest;
import com.healthnova.hospitalmanagement.entity.LabTestMaster;
import com.healthnova.hospitalmanagement.repository.LabTestMasterRepository;
import com.healthnova.hospitalmanagement.dto.CreateDepartmentRequest;
import com.healthnova.hospitalmanagement.entity.Department;
import com.healthnova.hospitalmanagement.repository.DepartmentRepository;
import com.healthnova.hospitalmanagement.dto.AdminDashboardResponse;
import java.time.LocalDate;
import com.healthnova.hospitalmanagement.entity.TechnicianLabTest;
import com.healthnova.hospitalmanagement.repository.TechnicianLabTestRepository;
import com.healthnova.hospitalmanagement.repository.BillingRepository;
import com.healthnova.hospitalmanagement.entity.Billing;
import java.time.LocalDateTime;
@Service
public class AdminService {
    @Autowired
    private LabTechnicianRepository
            labTechnicianRepository;
    @Autowired
    private PharmacistRepository pharmacistRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private TechnicianLabTestRepository technicianLabTestRepository;
    @Autowired
    private AppointmentRepository appointmentRepository;
    @Autowired
    private BillingRepository billingRepository;
    @Autowired
    private LabRequestRepository labRequestRepository;
    @Autowired
    private DoctorRepository doctorRepository;
    @Autowired
    private MedicineRepository medicineRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private BillingStaffRepository billingStaffRepository;
    @Autowired
    private LabTestMasterRepository labTestMasterRepository;
    @Autowired
    private DepartmentRepository departmentRepository;
    // Create Doctor
    public String createDoctor(CreateDoctorRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email Already Exists");
        }
        if (userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new RuntimeException("Phone Number Already Exists");
        }

        long count = doctorRepository.count();

        String doctorId =
                "DOC" + String.format("%04d", count + 1);

        // Create Login User
        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        user.setRole("DOCTOR");
        user.setVerified(true);
        user.setActive(true);

        userRepository.save(user);

        // Create Doctor Details
        Doctor doctor = new Doctor();

        doctor.setDoctorId(doctorId);
        doctor.setName(request.getName());
        doctor.setEmail(request.getEmail());
        doctor.setPhoneNumber(request.getPhoneNumber());
        doctor.setGender(request.getGender());
        doctor.setDepartment(request.getDepartment());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setQualification(request.getQualification());
        doctor.setExperience(request.getExperience());
        doctor.setConsultationFee(
                request.getConsultationFee()
        );

// AVAILABLE / ON_LEAVE
        doctor.setAvailability(
                request.getAvailability()
        );
        System.out.println("Availability = " + request.getAvailability());
        System.out.println("Working Hours = " + request.getWorkingHours());
        System.out.println("Specialization = " + request.getSpecialization());
// 9:00 AM - 5:00 PM
        doctor.setWorkingHours(
                request.getWorkingHours()
        );

        doctor.setAddress(
                request.getAddress()
        );
        doctorRepository.save(doctor);

        return "Doctor Created Successfully";
    }
    // View All Doctors
    public List<Doctor> getAllDoctors() {

        return doctorRepository.findAll();

    }
    // View Single Doctor
    public Doctor getDoctor(String doctorId) {

        Doctor doctor =
                doctorRepository.findByDoctorId(doctorId);

        if (doctor == null) {

            throw new RuntimeException(
                    "Doctor Not Found"
            );
        }

        return doctor;
    }
    // Update Doctor
    public String updateDoctor(
            String doctorId,
            CreateDoctorRequest request) {

        Doctor doctor =
                doctorRepository.findByDoctorId(doctorId);

        if (doctor == null) {
            throw new RuntimeException("Doctor Not Found");
        }

        // Check Duplicate Email
        if (!doctor.getEmail().equals(request.getEmail())
                && userRepository.existsByEmail(request.getEmail())) {

            throw new RuntimeException("Email Already Exists");
        }

        // Check Duplicate Phone Number
        if (!doctor.getPhoneNumber().equals(request.getPhoneNumber())
                && userRepository.existsByPhoneNumber(request.getPhoneNumber())) {

            throw new RuntimeException("Phone Number Already Exists");
        }

        String oldEmail = doctor.getEmail();

        doctor.setName(request.getName());
        doctor.setEmail(request.getEmail());
        doctor.setPhoneNumber(request.getPhoneNumber());
        doctor.setGender(request.getGender());
        doctor.setDepartment(request.getDepartment());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setQualification(request.getQualification());
        doctor.setExperience(request.getExperience());
        doctor.setConsultationFee(
                request.getConsultationFee()
        );

        doctor.setAvailability(
                request.getAvailability()
        );

        doctor.setWorkingHours(
                request.getWorkingHours()
        );

        doctor.setAddress(
                request.getAddress()
        );
        doctorRepository.save(doctor);

        User user = userRepository.findByEmail(oldEmail);

        if (user != null) {

            user.setName(request.getName());
            user.setEmail(request.getEmail());
            user.setPhoneNumber(request.getPhoneNumber());

            if (request.getPassword() != null &&
                    !request.getPassword().isBlank()) {

                user.setPassword(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                );
            }

            userRepository.save(user);
        }

        return "Doctor Updated Successfully";
    }
    // Activate / Deactivate Doctor
    public String updateDoctorStatus(
            String doctorId,
            UpdateStatusRequest request) {

        Doctor doctor =
                doctorRepository.findByDoctorId(doctorId);

        if (doctor == null) {

            throw new RuntimeException(
                    "Doctor Not Found"
            );
        }

        doctor.setActive(request.isActive());

        doctorRepository.save(doctor);
        User user =
                userRepository.findByEmail(
                        doctor.getEmail()
                );

        if (user != null) {

            user.setActive(
                    request.isActive()
            );

            userRepository.save(user);
        }
        return request.isActive()
                ? "Doctor Activated Successfully"
                : "Doctor Deactivated Successfully";
    }
    public String updateDoctorAvailability(
            String doctorId,
            UpdateDoctorAvailabilityRequest request) {

        Doctor doctor =
                doctorRepository.findByDoctorId(
                        doctorId
                );

        if (doctor == null) {

            throw new RuntimeException(
                    "Doctor Not Found"
            );
        }

        if (!request.getAvailability().equals("AVAILABLE") &&
                !request.getAvailability().equals("ON_LEAVE")) {

            throw new RuntimeException(
                    "Invalid Availability Status"
            );
        }

        doctor.setAvailability(
                request.getAvailability()
        );

        doctorRepository.save(
                doctor
        );

        return "Doctor Availability Updated Successfully";
    }
    // Create Receptionist
    public String createReceptionist(
            CreateReceptionistRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email Already Exists");
        }
        if (userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new RuntimeException("Phone Number Already Exists");
        }
        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        user.setRole("RECEPTIONIST");
        user.setVerified(true);
        user.setActive(true);

        userRepository.save(user);

        return "Receptionist Created Successfully";
    }
    // View All Receptionists
    public List<User> getAllReceptionists() {

        return userRepository.findByRole("RECEPTIONIST");

    }
    // View Receptionist
    public User getReceptionist(Long id) {

        User user =
                userRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Receptionist Not Found"));

        if (!user.getRole().equals("RECEPTIONIST")) {

            throw new RuntimeException("Receptionist Not Found");
        }

        return user;
    }
    public String updateReceptionist(
            Long id,
            CreateReceptionistRequest request) {

        User user =
                userRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Receptionist Not Found"));

        if (!user.getRole().equals("RECEPTIONIST")) {

            throw new RuntimeException("Receptionist Not Found");
        }

        // Check Duplicate Email
        if (!user.getEmail().equals(request.getEmail())
                && userRepository.existsByEmail(request.getEmail())) {

            throw new RuntimeException("Email Already Exists");
        }

        // Check Duplicate Phone
        if (!user.getPhoneNumber().equals(request.getPhoneNumber())
                && userRepository.existsByPhoneNumber(request.getPhoneNumber())) {

            throw new RuntimeException("Phone Number Already Exists");
        }

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());

        if (request.getPassword() != null &&
                !request.getPassword().isBlank()) {

            user.setPassword(
                    passwordEncoder.encode(
                            request.getPassword()
                    )
            );
        }

        userRepository.save(user);

        return "Receptionist Updated Successfully";
    }
    public String updateReceptionistStatus(
            Long id,
            UpdateStatusRequest request) {

        User user =
                userRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Receptionist Not Found"));

        if (!user.getRole().equals("RECEPTIONIST")) {

            throw new RuntimeException("Receptionist Not Found");
        }

        user.setActive(request.isActive());

        userRepository.save(user);

        return request.isActive()
                ? "Receptionist Activated Successfully"
                : "Receptionist Deactivated Successfully";
    }
    // Create Lab Technician
    public String createLabTechnician(
            CreateLabTechnicianRequest request) {

        if (userRepository.existsByEmail(
                request.getEmail())) {

            throw new RuntimeException(
                    "Email Already Exists"
            );
        }
        if (userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new RuntimeException("Phone Number Already Exists");
        }
        long count = labTechnicianRepository.count();

        String technicianId =
                "LABTECH" + String.format("%04d",
                        count + 1);

        // Create Login User
        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(
                request.getPhoneNumber()
        );

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        user.setRole("LAB_TECHNICIAN");
        user.setVerified(true);
        user.setActive(true);

        userRepository.save(user);

        // Create Lab Technician Details
        LabTechnician technician =
                new LabTechnician();

        technician.setTechnicianId(
                technicianId
        );

        technician.setName(
                request.getName()
        );

        technician.setEmail(
                request.getEmail()
        );

        technician.setPhoneNumber(
                request.getPhoneNumber()
        );

        technician.setGender(
                request.getGender()
        );

        technician.setDepartment(
                request.getDepartment()
        );

        technician.setQualification(
                request.getQualification()
        );

        technician.setExperience(
                request.getExperience()
        );

        technician.setShift(
                request.getShift()
        );

        technician.setAddress(
                request.getAddress()
        );

        labTechnicianRepository.save(
                technician
        );
        if (request.getLabTestId() != null &&
                !request.getLabTestId().isBlank()) {

            TechnicianLabTest technicianLabTest =
                    new TechnicianLabTest();

            technicianLabTest.setTechnicianId(
                    technician.getTechnicianId()
            );

            technicianLabTest.setLabTestId(
                    request.getLabTestId()
            );

            technicianLabTestRepository.save(
                    technicianLabTest
            );
        }
        return "Lab Technician Created Successfully";
    }
    // View All Lab Technicians
    public List<LabTechnician> getAllLabTechnicians() {

        return labTechnicianRepository.findAll();

    }
    // View Single Lab Technician
    public LabTechnician getLabTechnician(
            String technicianId) {

        LabTechnician technician =
                labTechnicianRepository.findByTechnicianId(
                        technicianId
                );

        if (technician == null) {
            throw new RuntimeException(
                    "Lab Technician Not Found"
            );
        }

        return technician;
    }
    // Update Lab Technician
    public String updateLabTechnician(
            String technicianId,
            CreateLabTechnicianRequest request) {

        LabTechnician technician =
                labTechnicianRepository.findByTechnicianId(
                        technicianId
                );

        if (technician == null) {
            throw new RuntimeException(
                    "Lab Technician Not Found"
            );
        }

        if (!technician.getEmail().equals(request.getEmail())
                && userRepository.existsByEmail(request.getEmail())) {

            throw new RuntimeException("Email Already Exists");
        }

        if (!technician.getPhoneNumber().equals(request.getPhoneNumber())
                && userRepository.existsByPhoneNumber(request.getPhoneNumber())) {

            throw new RuntimeException("Phone Number Already Exists");
        }

        String oldEmail = technician.getEmail();

        technician.setName(request.getName());
        technician.setEmail(request.getEmail());
        technician.setPhoneNumber(request.getPhoneNumber());
        technician.setGender(request.getGender());
        technician.setDepartment(request.getDepartment());
        technician.setQualification(request.getQualification());
        technician.setExperience(request.getExperience());
        technician.setShift(request.getShift());
        technician.setAddress(request.getAddress());

        labTechnicianRepository.save(technician);

        User user = userRepository.findByEmail(oldEmail);

        if (user != null) {

            user.setName(request.getName());
            user.setEmail(request.getEmail());
            user.setPhoneNumber(request.getPhoneNumber());

            if (request.getPassword() != null &&
                    !request.getPassword().isBlank()) {

                user.setPassword(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                );
            }

            userRepository.save(user);
        }

        return "Lab Technician Updated Successfully";
    }
    // Activate / Deactivate Lab Technician
    public String updateLabTechnicianStatus(
            String technicianId,
            UpdateStatusRequest request) {

        LabTechnician technician =
                labTechnicianRepository.findByTechnicianId(
                        technicianId
                );

        if (technician == null) {
            throw new RuntimeException(
                    "Lab Technician Not Found"
            );
        }

        technician.setActive(request.isActive());

        labTechnicianRepository.save(technician);

        User user =
                userRepository.findByEmail(
                        technician.getEmail()
                );

        if (user != null) {
            user.setActive(request.isActive());
            userRepository.save(user);
        }

        return request.isActive()
                ? "Lab Technician Activated Successfully"
                : "Lab Technician Deactivated Successfully";
    }
    // Create Pharmacist
    public String createPharmacist(
            CreatePharmacistRequest request) {

        if (userRepository.existsByEmail(
                request.getEmail())) {

            throw new RuntimeException(
                    "Email Already Exists"
            );
        }

        if (userRepository.existsByPhoneNumber(
                request.getPhoneNumber())) {

            throw new RuntimeException(
                    "Phone Number Already Exists"
            );
        }

        long count = pharmacistRepository.count();

        String pharmacistId =
                "PHARM" + String.format("%04d",
                        count + 1);

        // Create Login User
        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(
                request.getPhoneNumber()
        );

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        user.setRole("PHARMACIST");
        user.setVerified(true);
        user.setActive(true);

        userRepository.save(user);

        // Create Pharmacist Details
        Pharmacist pharmacist =
                new Pharmacist();

        pharmacist.setPharmacistId(
                pharmacistId
        );

        pharmacist.setName(
                request.getName()
        );

        pharmacist.setEmail(
                request.getEmail()
        );

        pharmacist.setPhoneNumber(
                request.getPhoneNumber()
        );

        pharmacist.setGender(
                request.getGender()
        );

        pharmacist.setQualification(
                request.getQualification()
        );

        pharmacist.setExperience(
                request.getExperience()
        );

        pharmacist.setLicenseNumber(
                request.getLicenseNumber()
        );

        pharmacist.setShift(
                request.getShift()
        );

        pharmacist.setAddress(
                request.getAddress()
        );

        pharmacistRepository.save(
                pharmacist
        );

        return "Pharmacist Created Successfully";
    }
    // View All Pharmacists
    public List<Pharmacist> getAllPharmacists() {

        return pharmacistRepository.findAll();

    }
    // View Single Pharmacist
    public Pharmacist getPharmacist(
            String pharmacistId) {

        Pharmacist pharmacist =
                pharmacistRepository.findByPharmacistId(
                        pharmacistId
                );

        if (pharmacist == null) {

            throw new RuntimeException(
                    "Pharmacist Not Found"
            );
        }

        return pharmacist;
    }
    // Update Pharmacist
    public String updatePharmacist(
            String pharmacistId,
            CreatePharmacistRequest request) {

        Pharmacist pharmacist =
                pharmacistRepository.findByPharmacistId(
                        pharmacistId
                );

        if (pharmacist == null) {

            throw new RuntimeException(
                    "Pharmacist Not Found"
            );
        }

// Check Duplicate Email
        if (!pharmacist.getEmail().equals(request.getEmail())
                && userRepository.existsByEmail(request.getEmail())) {

            throw new RuntimeException("Email Already Exists");
        }

// Check Duplicate Phone
        if (!pharmacist.getPhoneNumber().equals(request.getPhoneNumber())
                && userRepository.existsByPhoneNumber(request.getPhoneNumber())) {

            throw new RuntimeException("Phone Number Already Exists");
        }

        String oldEmail = pharmacist.getEmail();

        pharmacist.setName(request.getName());
        pharmacist.setEmail(request.getEmail());
        pharmacist.setPhoneNumber(request.getPhoneNumber());
        pharmacist.setGender(request.getGender());
        pharmacist.setQualification(request.getQualification());
        pharmacist.setExperience(request.getExperience());
        pharmacist.setLicenseNumber(request.getLicenseNumber());
        pharmacist.setShift(request.getShift());
        pharmacist.setAddress(request.getAddress());

        pharmacistRepository.save(pharmacist);

        User user = userRepository.findByEmail(oldEmail);

        if (user != null) {

            user.setName(request.getName());
            user.setEmail(request.getEmail());
            user.setPhoneNumber(request.getPhoneNumber());

            if (request.getPassword() != null &&
                    !request.getPassword().isBlank()) {

                user.setPassword(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                );
            }

            userRepository.save(user);
        }

        return "Pharmacist Updated Successfully";
    }
    // Activate / Deactivate Pharmacist
    public String updatePharmacistStatus(
            String pharmacistId,
            UpdateStatusRequest request) {

        Pharmacist pharmacist =
                pharmacistRepository.findByPharmacistId(
                        pharmacistId
                );

        if (pharmacist == null) {

            throw new RuntimeException(
                    "Pharmacist Not Found"
            );
        }

        pharmacist.setActive(request.isActive());

        pharmacistRepository.save(pharmacist);

        User user =
                userRepository.findByEmail(
                        pharmacist.getEmail()
                );

        if (user != null) {

            user.setActive(request.isActive());

            userRepository.save(user);
        }

        return request.isActive()
                ? "Pharmacist Activated Successfully"
                : "Pharmacist Deactivated Successfully";
    }
    // Create Billing Staff
    public String createBillingStaff(
            CreateBillingStaffRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email Already Exists");
        }

        if (userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new RuntimeException("Phone Number Already Exists");
        }

        long count = billingStaffRepository.count();

        String staffId =
                "BILLSTAFF" + String.format("%04d", count + 1);

        // Create Login User
        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        user.setRole("BILLING_STAFF");
        user.setVerified(true);
        user.setActive(true);

        userRepository.save(user);

        // Create Billing Staff Details
        BillingStaff staff = new BillingStaff();

        staff.setStaffId(staffId);
        staff.setName(request.getName());
        staff.setEmail(request.getEmail());
        staff.setPhoneNumber(request.getPhoneNumber());
        staff.setGender(request.getGender());
        staff.setQualification(request.getQualification());
        staff.setExperience(request.getExperience());
        staff.setShift(request.getShift());
        staff.setAddress(request.getAddress());

        billingStaffRepository.save(staff);

        return "Billing Staff Created Successfully";
    }
    // View All Billing Staff
    public List<BillingStaff> getAllBillingStaff() {

        return billingStaffRepository.findAll();

    }
    // View Single Billing Staff
    public BillingStaff getBillingStaff(
            String staffId) {

        BillingStaff staff =
                billingStaffRepository.findByStaffId(
                        staffId
                );

        if (staff == null) {

            throw new RuntimeException(
                    "Billing Staff Not Found"
            );
        }

        return staff;
    }
    // Update Billing Staff
    public String updateBillingStaff(
            String staffId,
            CreateBillingStaffRequest request) {

        BillingStaff staff =
                billingStaffRepository.findByStaffId(
                        staffId
                );

        if (staff == null) {

            throw new RuntimeException(
                    "Billing Staff Not Found"
            );
        }
// Check Duplicate Email
        if (!staff.getEmail().equals(request.getEmail())
                && userRepository.existsByEmail(request.getEmail())) {

            throw new RuntimeException("Email Already Exists");
        }

// Check Duplicate Phone
        if (!staff.getPhoneNumber().equals(request.getPhoneNumber())
                && userRepository.existsByPhoneNumber(request.getPhoneNumber())) {

            throw new RuntimeException("Phone Number Already Exists");
        }
        String oldEmail = staff.getEmail();

        staff.setName(request.getName());
        staff.setEmail(request.getEmail());
        staff.setPhoneNumber(request.getPhoneNumber());
        staff.setGender(request.getGender());
        staff.setQualification(request.getQualification());
        staff.setExperience(request.getExperience());
        staff.setShift(request.getShift());
        staff.setAddress(request.getAddress());

        billingStaffRepository.save(staff);

        User user =
                userRepository.findByEmail(oldEmail);

        if (user != null) {

            user.setName(request.getName());
            user.setEmail(request.getEmail());
            user.setPhoneNumber(request.getPhoneNumber());

            if (request.getPassword() != null &&
                    !request.getPassword().isBlank()) {

                user.setPassword(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                );
            }

            userRepository.save(user);
        }

        return "Billing Staff Updated Successfully";
    }
    // Activate / Deactivate Billing Staff
    public String updateBillingStaffStatus(
            String staffId,
            UpdateStatusRequest request) {

        BillingStaff staff =
                billingStaffRepository.findByStaffId(
                        staffId
                );

        if (staff == null) {

            throw new RuntimeException(
                    "Billing Staff Not Found"
            );
        }

        staff.setActive(request.isActive());

        billingStaffRepository.save(staff);

        User user =
                userRepository.findByEmail(
                        staff.getEmail()
                );

        if (user != null) {

            user.setActive(request.isActive());

            userRepository.save(user);
        }

        return request.isActive()
                ? "Billing Staff Activated Successfully"
                : "Billing Staff Deactivated Successfully";
    }
    // Create Medicine
    public String createMedicine(
            CreateMedicineRequest request) {

        // Check Duplicate Medicine Name
        if (medicineRepository.existsByMedicineNameIgnoreCase(
                request.getMedicineName())) {

            throw new RuntimeException(
                    "Medicine Already Exists"
            );
        }

        long count = medicineRepository.count();

        String medicineId =
                "MED" + String.format("%04d",
                        count + 1);

        Medicine medicine = new Medicine();

        medicine.setMedicineId(medicineId);

        medicine.setMedicineName(
                request.getMedicineName()
        );

        medicine.setCategory(
                request.getCategory()
        );

        medicine.setManufacturer(
                request.getManufacturer()
        );

        medicine.setPrice(
                request.getPrice()
        );

        medicine.setStockQuantity(
                request.getStockQuantity()
        );



        if (request.getStockQuantity() <= 0) {
            medicine.setStatus("OUT_OF_STOCK");
        } else {
            medicine.setStatus("AVAILABLE");
        }

        medicineRepository.save(medicine);

        return "Medicine Added Successfully";
    }
    // View All Medicines
    public List<Medicine> getAllMedicines() {

        return medicineRepository.findAll();

    }
    // View Single Medicine
    public Medicine getMedicine(
            String medicineId) {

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
    public String updateMedicine(
            String medicineId,
            CreateMedicineRequest request) {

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
                request.getMedicineName()
        );

        medicine.setCategory(
                request.getCategory()
        );

        medicine.setManufacturer(
                request.getManufacturer()
        );

        medicine.setPrice(
                request.getPrice()
        );

        medicine.setStockQuantity(
                request.getStockQuantity()
        );



        medicineRepository.save(medicine);

        return "Medicine Updated Successfully";
    }
    // Activate / Deactivate Medicine
    public String updateMedicineStatus(
            String medicineId,
            UpdateStatusRequest request) {

        Medicine medicine =
                medicineRepository.findByMedicineId(
                        medicineId
                );

        if (medicine == null) {

            throw new RuntimeException(
                    "Medicine Not Found"
            );
        }

        medicine.setStatus(
                request.isActive()
                        ? "ACTIVE"
                        : "INACTIVE"
        );

        medicineRepository.save(medicine);

        return request.isActive()
                ? "Medicine Activated Successfully"
                : "Medicine Deactivated Successfully";
    }
    // Create Lab Test
    public String createLabTest(
            CreateLabTestMasterRequest request) {

        LabTestMaster existing =
                labTestMasterRepository.findByTestName(
                        request.getTestName()
                );

        if (existing != null) {

            throw new RuntimeException(
                    "Lab Test Already Exists"
            );
        }

        long count =
                labTestMasterRepository.count();

        String labTestId =
                "TEST" + String.format("%04d",
                        count + 1);

        LabTestMaster labTest =
                new LabTestMaster();

        labTest.setLabTestId(labTestId);
        labTest.setTestName(
                request.getTestName()
        );
        labTest.setCategory(
                request.getCategory()
        );
        labTest.setPrice(
                request.getPrice()
        );


        labTest.setStatus("ACTIVE");

        labTestMasterRepository.save(
                labTest
        );

        return "Lab Test Added Successfully";
    }
    // View All Lab Tests
    public List<LabTestMaster> getAllLabTests() {

        return labTestMasterRepository.findAll();

    }
    // View Single Lab Test
    public LabTestMaster getLabTest(
            String labTestId) {

        LabTestMaster labTest =
                labTestMasterRepository.findByLabTestId(
                        labTestId
                );

        if (labTest == null) {

            throw new RuntimeException(
                    "Lab Test Not Found"
            );
        }

        return labTest;
    }
    // Update Lab Test
    public String updateLabTest(
            String labTestId,
            CreateLabTestMasterRequest request) {

        LabTestMaster labTest =
                labTestMasterRepository.findByLabTestId(
                        labTestId
                );

        if (labTest == null) {

            throw new RuntimeException(
                    "Lab Test Not Found"
            );
        }

        labTest.setTestName(
                request.getTestName()
        );

        labTest.setCategory(
                request.getCategory()
        );

        labTest.setPrice(
                request.getPrice()
        );


        labTestMasterRepository.save(
                labTest
        );

        return "Lab Test Updated Successfully";
    }
    // Activate / Deactivate Lab Test
    public String updateLabTestStatus(
            String labTestId,
            UpdateStatusRequest request) {

        LabTestMaster labTest =
                labTestMasterRepository.findByLabTestId(
                        labTestId
                );

        if (labTest == null) {

            throw new RuntimeException(
                    "Lab Test Not Found"
            );
        }

        labTest.setStatus(
                request.isActive()
                        ? "ACTIVE"
                        : "INACTIVE"
        );

        labTestMasterRepository.save(
                labTest
        );

        return request.isActive()
                ? "Lab Test Activated Successfully"
                : "Lab Test Deactivated Successfully";
    }
    // Create Department
    public String createDepartment(
            CreateDepartmentRequest request) {

        Department existing =
                departmentRepository.findByDepartmentName(
                        request.getDepartmentName()
                );

        if (existing != null) {

            throw new RuntimeException(
                    "Department Already Exists"
            );
        }

        long count = departmentRepository.count();

        String departmentId =
                "DEPT" + String.format("%04d",
                        count + 1);

        Department department = new Department();

        department.setDepartmentId(departmentId);
        department.setDepartmentName(
                request.getDepartmentName()
        );

        department.setStatus("ACTIVE");

        departmentRepository.save(department);

        return "Department Added Successfully";
    }
    // View All Departments
    public List<Department> getAllDepartments() {

        return departmentRepository.findAll();

    }
    // View Single Department
    public Department getDepartment(
            String departmentId) {

        Department department =
                departmentRepository.findByDepartmentId(
                        departmentId
                );

        if (department == null) {

            throw new RuntimeException(
                    "Department Not Found"
            );
        }

        return department;
    }
    // Update Department
    public String updateDepartment(
            String departmentId,
            CreateDepartmentRequest request) {

        Department department =
                departmentRepository.findByDepartmentId(
                        departmentId
                );

        if (department == null) {

            throw new RuntimeException(
                    "Department Not Found"
            );
        }

        department.setDepartmentName(
                request.getDepartmentName()
        );

        departmentRepository.save(
                department
        );

        return "Department Updated Successfully";
    }
    // Activate / Deactivate Department
    public String updateDepartmentStatus(
            String departmentId,
            UpdateStatusRequest request) {

        Department department =
                departmentRepository.findByDepartmentId(
                        departmentId
                );

        if (department == null) {

            throw new RuntimeException(
                    "Department Not Found"
            );
        }

        department.setStatus(
                request.isActive()
                        ? "ACTIVE"
                        : "INACTIVE"
        );

        departmentRepository.save(
                department
        );

        return request.isActive()
                ? "Department Activated Successfully"
                : "Department Deactivated Successfully";
    }
    // Admin Dashboard
    public AdminDashboardResponse getDashboard() {

        AdminDashboardResponse dashboard =
                new AdminDashboardResponse();

        dashboard.setTotalDoctors(
                doctorRepository.count()
        );

        dashboard.setTotalReceptionists(
                userRepository.findByRole(
                        "RECEPTIONIST"
                ).size()
        );

        dashboard.setTotalLabTechnicians(
                labTechnicianRepository.count()
        );

        dashboard.setTotalPharmacists(
                pharmacistRepository.count()
        );

        dashboard.setTotalBillingStaff(
                billingStaffRepository.count()
        );

        dashboard.setTotalPatients(
                patientRepository.count()
        );

        dashboard.setTodayAppointments(
                appointmentRepository.countByAppointmentDate(
                        LocalDate.now()
                )
        );

        dashboard.setPendingLabRequests(
                labRequestRepository.findByStatus(
                        "PENDING"
                ).size()
        );

        dashboard.setLowStockMedicines(
                medicineRepository.findByStockQuantityLessThan(
                        10
                ).size()
        );

        // Billing module isn't integrated yet,
        // so revenue is 0 for now.
        LocalDateTime start = LocalDate.now().atStartOfDay();
        LocalDateTime end = start.plusDays(1);

        double todayRevenue =
                billingRepository.findByPaidAtBetween(start, end)
                        .stream()
                        .mapToDouble(Billing::getTotalAmount)
                        .sum();

        dashboard.setTodayRevenue(todayRevenue);
        return dashboard;
    }
}