package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.dto.BillingResponse;
import com.healthnova.hospitalmanagement.dto.CreateBillRequest;
import com.healthnova.hospitalmanagement.entity.*;
import com.healthnova.hospitalmanagement.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.healthnova.hospitalmanagement.dto.BillingDashboardResponse;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BillingService {

    @Autowired
    private BillingRepository billingRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private LabRequestRepository labRequestRepository;

    @Autowired
    private LabTestMasterRepository labTestMasterRepository;

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @Autowired
    private PrescriptionItemRepository prescriptionItemRepository;

    @Autowired
    private UserService userService;

    public BillingResponse generateBill(
            CreateBillRequest request) {

        Appointment appointment =
                appointmentRepository.findByAppointmentId(
                        request.getAppointmentId()
                );

        if (appointment == null) {
            throw new RuntimeException(
                    "Appointment Not Found"
            );
        }

        Billing existingBill =
                billingRepository.findByAppointmentId(
                        request.getAppointmentId()
                );

        if (existingBill != null) {
            throw new RuntimeException(
                    "Bill Already Generated"
            );
        }

        Doctor doctor =
                doctorRepository.findByDoctorId(
                        appointment.getDoctorId()
                );

        if (doctor == null) {
            throw new RuntimeException(
                    "Doctor Not Found"
            );
        }

        double consultationFee =
                doctor.getConsultationFee();

        double labCharges = 0;

        List<LabRequest> requests =
                labRequestRepository.findByAppointmentId(
                        appointment.getAppointmentId()
                );

        for (LabRequest labRequest : requests) {

            LabTestMaster labTest =
                    labTestMasterRepository.findByLabTestId(
                            labRequest.getLabTestId()
                    );

            if (labTest != null) {
                labCharges += labTest.getPrice();
            }
        }

        double medicineCharges = 0;

        Prescription prescription =
                prescriptionRepository.findByAppointmentId(
                        appointment.getAppointmentId()
                );

        if (prescription != null) {

            List<PrescriptionItem> items =
                    prescriptionItemRepository.findByPrescriptionId(
                            prescription.getPrescriptionId()
                    );

            for (PrescriptionItem item : items) {
                medicineCharges += item.getTotalPrice();
            }
        }

        double extraCharges =
                request.getExtraCharges() == null
                        ? 0
                        : request.getExtraCharges();

        double discount =
                request.getDiscount() == null
                        ? 0
                        : request.getDiscount();

        double totalAmount =
                consultationFee
                        + labCharges
                        + medicineCharges
                        + extraCharges
                        - discount;

        User loggedInUser =
                userService.getLoggedInUser();

        Billing billing =
                new Billing();

        long count =
                billingRepository.count();

        billing.setBillId(
                "BILL" + String.format(
                        "%04d",
                        count + 1
                )
        );

        billing.setAppointmentId(
                appointment.getAppointmentId()
        );

        billing.setPatientId(
                appointment.getPatientId()
        );

        billing.setPatientName(
                appointment.getPatientName()
        );

        billing.setConsultationFee(
                consultationFee
        );

        billing.setLabCharges(
                labCharges
        );

        billing.setMedicineCharges(
                medicineCharges
        );

        billing.setExtraCharges(
                extraCharges
        );

        billing.setDiscount(
                discount
        );

        billing.setTotalAmount(
                totalAmount
        );

        billing.setPaymentMethod(
                request.getPaymentMethod()
        );

        billing.setPaymentStatus(
                "PAID"
        );

        billing.setGeneratedBy(
                loggedInUser.getName()
        );

        billing.setPaidAt(
                LocalDateTime.now()
        );

        Billing savedBill =
                billingRepository.save(
                        billing
                );

        BillingResponse response =
                new BillingResponse();

        response.setBillId(
                savedBill.getBillId()
        );

        response.setPatientName(
                savedBill.getPatientName()
        );

        response.setConsultationFee(
                savedBill.getConsultationFee()
        );

        response.setLabCharges(
                savedBill.getLabCharges()
        );

        response.setMedicineCharges(
                savedBill.getMedicineCharges()
        );

        response.setExtraCharges(
                savedBill.getExtraCharges()
        );

        response.setDiscount(
                savedBill.getDiscount()
        );

        response.setTotalAmount(
                savedBill.getTotalAmount()
        );

        response.setPaymentStatus(
                savedBill.getPaymentStatus()
        );

        return response;
    }
    // View All Bills
    public List<Billing> getAllBills() {

        return billingRepository.findAll();
    }

    // View Single Bill
    public Billing getBill(
            String billId) {

        Billing bill =
                billingRepository.findByBillId(
                        billId
                );

        if (bill == null) {

            throw new RuntimeException(
                    "Bill Not Found"
            );
        }

        return bill;
    }

    // Patient Bill History
    public List<Billing> getPatientBills(
            String patientId) {

        return billingRepository.findByPatientId(
                patientId
        );
    }
    public BillingDashboardResponse getDashboard() {

        BillingDashboardResponse response =
                new BillingDashboardResponse();

        response.setTotalBills(
                billingRepository.count()
        );

        response.setPaidBills(
                billingRepository.countByPaymentStatus(
                        "PAID"
                )
        );

        response.setPendingPayments(
                billingRepository.countByPaymentStatus(
                        "PENDING"
                )
        );

        LocalDate today =
                LocalDate.now();

        LocalDateTime start =
                today.atStartOfDay();

        LocalDateTime end =
                today.atTime(23,59,59);

        response.setTodayBills(
                billingRepository.countByPaidAtBetween(
                        start,
                        end
                )
        );

        double totalRevenue = 0;

        for (Billing bill :
                billingRepository.findAll()) {

            totalRevenue +=
                    bill.getTotalAmount();
        }

        response.setTotalRevenue(
                totalRevenue
        );

        double todayRevenue = 0;

        for (Billing bill :
                billingRepository.findByPaidAtBetween(
                        start,
                        end
                )) {

            todayRevenue +=
                    bill.getTotalAmount();
        }

        response.setTodayRevenue(
                todayRevenue
        );

        return response;
    }
}