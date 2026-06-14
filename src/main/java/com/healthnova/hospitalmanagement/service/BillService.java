package com.healthnova.hospitalmanagement.service;
import com.healthnova.hospitalmanagement.dto.BillingDashboardResponse;
import com.healthnova.hospitalmanagement.entity.Bill;
import com.healthnova.hospitalmanagement.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    public Bill saveBill(Bill bill) {
        return billRepository.save(bill);
    }

    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    public Bill getBillById(Long id) {
        return billRepository.findById(id).orElse(null);
    }

    public Bill updateBill(Long id, Bill bill) {

        Bill existingBill =
                billRepository.findById(id).orElse(null);

        if (existingBill == null) {
            return null;
        }

        existingBill.setBillId(bill.getBillId());
        existingBill.setPatientId(bill.getPatientId());
        existingBill.setPatientName(bill.getPatientName());
        existingBill.setDoctorName(bill.getDoctorName());
        existingBill.setAppointmentId(bill.getAppointmentId());
        existingBill.setTreatment(bill.getTreatment());
        existingBill.setAmount(bill.getAmount());
        existingBill.setGst(bill.getGst());
        existingBill.setTotalAmount(
                bill.getAmount() + (bill.getAmount() * bill.getGst() / 100)
        );
        existingBill.setPaymentStatus(
                bill.getPaymentStatus());

        return billRepository.save(existingBill);
    }

    public void deleteBill(Long id) {
        billRepository.deleteById(id);
    }

    public List<Bill> searchByPatientName(
            String patientName) {

        return billRepository
                .findByPatientNameContainingIgnoreCase(patientName);
    }

    public List<Bill> searchByBillId(
            String billId) {

        return billRepository
                .findByBillIdContainingIgnoreCase(billId);
    }

    public List<Bill> searchByPaymentStatus(
            String paymentStatus) {

        return billRepository
                .findByPaymentStatus(paymentStatus);
    }
    public BillingDashboardResponse getDashboardData() {

        BillingDashboardResponse response =
                new BillingDashboardResponse();

        response.setTotalBills(
                billRepository.count());

        response.setPaidBills(
                billRepository.countByPaymentStatus("PAID"));

        response.setPendingBills(
                billRepository.countByPaymentStatus("PENDING"));

        double totalRevenue = billRepository.findAll()
                .stream()
                .mapToDouble(Bill::getTotalAmount)
                .sum();

        response.setTotalRevenue(totalRevenue);

        return response;
    }
    public double getTodayRevenue() {

        return billRepository.findAll()
                .stream()
                .filter(bill ->
                        bill.getBillDate().equals(LocalDate.now()))
                .mapToDouble(Bill::getTotalAmount)
                .sum();
    }
    public double getMonthlyRevenue() {

        LocalDate today = LocalDate.now();

        return billRepository.findAll()
                .stream()
                .filter(bill ->
                        bill.getBillDate().getMonth() ==
                                today.getMonth()
                                &&
                                bill.getBillDate().getYear() ==
                                        today.getYear())
                .mapToDouble(Bill::getTotalAmount)
                .sum();
    }
}