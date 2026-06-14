package com.healthnova.hospitalmanagement.service;
import java.time.LocalDate;
import com.healthnova.hospitalmanagement.dto.ReportDashboardResponse;
import com.healthnova.hospitalmanagement.entity.Bill;
import com.healthnova.hospitalmanagement.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.Year;
import java.time.YearMonth;
@Service
public class ReportService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @Autowired
    private MedicineRepository medicineRepository;

    public ReportDashboardResponse getDashboardReport() {

        ReportDashboardResponse response =
                new ReportDashboardResponse();

        response.setTotalPatients(
                patientRepository.count());

        response.setTotalDoctors(
                doctorRepository.count());

        response.setTotalAppointments(
                appointmentRepository.count());

        response.setTotalBills(
                billRepository.count());

        response.setTotalPrescriptions(
                prescriptionRepository.count());

        response.setTotalMedicines(
                medicineRepository.count());

        double totalRevenue =
                billRepository.findAll()
                        .stream()
                        .mapToDouble(Bill::getTotalAmount)
                        .sum();

        response.setTotalRevenue(
                totalRevenue);
        response.setTodayAppointments(
                appointmentRepository.countByAppointmentDate(
                        LocalDate.now()));

        response.setCompletedAppointments(
                appointmentRepository.countByStatus(
                        "COMPLETED"));

        response.setPendingAppointments(
                appointmentRepository.countByStatus(
                        "PENDING"));

        response.setCancelledAppointments(
                appointmentRepository.countByStatus(
                        "CANCELLED"));
        response.setCancelledAppointments(
                appointmentRepository.countByStatus(
                        "CANCELLED"));
        double todayRevenue =
                billRepository.findByBillDate(
                                LocalDate.now())
                        .stream()
                        .mapToDouble(Bill::getTotalAmount)
                        .sum();

        response.setTodayRevenue(
                todayRevenue);

        LocalDate firstDayOfMonth =
                YearMonth.now().atDay(1);

        LocalDate lastDayOfMonth =
                YearMonth.now().atEndOfMonth();

        double monthlyRevenue =
                billRepository.findByBillDateBetween(
                                firstDayOfMonth,
                                lastDayOfMonth)
                        .stream()
                        .mapToDouble(Bill::getTotalAmount)
                        .sum();

        response.setMonthlyRevenue(
                monthlyRevenue);

        LocalDate firstDayOfYear =
                Year.now().atDay(1);

        LocalDate lastDayOfYear =
                Year.now().atMonth(12).atEndOfMonth();

        double yearlyRevenue =
                billRepository.findByBillDateBetween(
                                firstDayOfYear,
                                lastDayOfYear)
                        .stream()
                        .mapToDouble(Bill::getTotalAmount)
                        .sum();

        response.setYearlyRevenue(
                yearlyRevenue);
        response.setLowStockMedicines(
                medicineRepository.countByQuantityLessThanEqual(
                        10));

        response.setExpiredMedicines(
                medicineRepository.countByExpiryDateBefore(
                        LocalDate.now()));

        response.setTodayPrescriptions(
                prescriptionRepository.countByPrescriptionDate(
                        LocalDate.now()));


        return response;
    }
}