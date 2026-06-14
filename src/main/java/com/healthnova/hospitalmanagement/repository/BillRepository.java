package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BillRepository
        extends JpaRepository<Bill, Long> {

    List<Bill> findByPatientNameContainingIgnoreCase(String patientName);

    List<Bill> findByBillIdContainingIgnoreCase(String billId);

    List<Bill> findByPaymentStatus(String paymentStatus);


    long countByPaymentStatus(String paymentStatus);

    long countByBillDate(LocalDate billDate);
    List<Bill> findAll();
    List<Bill> findByBillDate(LocalDate billDate);

    List<Bill> findByBillDateBetween(
            LocalDate startDate,
            LocalDate endDate);
}