package com.healthnova.hospitalmanagement.controller;
import com.healthnova.hospitalmanagement.dto.BillingDashboardResponse;
import com.healthnova.hospitalmanagement.entity.Bill;
import com.healthnova.hospitalmanagement.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.healthnova.hospitalmanagement.service.PdfService;
import java.util.List;
import com.healthnova.hospitalmanagement.repository.BillRepository;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
@RestController
@RequestMapping("/api/bills")
public class BillController {

    @Autowired
    private BillService billService;
    @Autowired
    private PdfService pdfService;
    @Autowired
    private BillRepository billRepository;

    @PostMapping
    public Bill createBill(
            @RequestBody Bill bill) {

        return billService.saveBill(bill);
    }

    @GetMapping
    public List<Bill> getAllBills() {

        return billService.getAllBills();
    }

    @GetMapping("/{id}")
    public Bill getBillById(
            @PathVariable Long id) {

        return billService.getBillById(id);
    }

    @PutMapping("/{id}")
    public Bill updateBill(
            @PathVariable Long id,
            @RequestBody Bill bill) {

        return billService.updateBill(id, bill);
    }

    @DeleteMapping("/{id}")
    public String deleteBill(
            @PathVariable Long id) {

        billService.deleteBill(id);

        return "Bill deleted successfully";
    }

    @GetMapping("/search/patient")
    public List<Bill> searchByPatientName(
            @RequestParam String patientName) {

        return billService.searchByPatientName(patientName);
    }

    @GetMapping("/search/bill")
    public List<Bill> searchByBillId(
            @RequestParam String billId) {

        return billService.searchByBillId(billId);
    }

    @GetMapping("/search/status")
    public List<Bill> searchByPaymentStatus(
            @RequestParam String paymentStatus) {

        return billService.searchByPaymentStatus(paymentStatus);
    }
    @GetMapping("/dashboard")
    public BillingDashboardResponse getDashboard() {

        return billService.getDashboardData();
    }
    @GetMapping("/revenue/today")
    public double getTodayRevenue() {

        return billService.getTodayRevenue();
    }
    @GetMapping("/revenue/month")
    public double getMonthlyRevenue() {

        return billService.getMonthlyRevenue();
    }
    @GetMapping("/{id}/invoice")
    public ResponseEntity<byte[]> downloadInvoice(
            @PathVariable Long id) {

        Bill bill =
                billRepository.findById(id)
                        .orElseThrow();

        byte[] pdf =
                pdfService.generateInvoicePdf(bill);

        return ResponseEntity.ok()
                .header(
                        "Content-Disposition",
                        "attachment; filename=invoice.pdf")
                .contentType(
                        MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}