package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.Billing;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface BillingRepository
        extends JpaRepository<Billing, Long> {

    Billing findByBillId(
            String billId
    );

    Billing findByAppointmentId(
            String appointmentId
    );

    List<Billing> findByPatientId(
            String patientId
    );

    List<Billing> findByPaymentStatus(
            String paymentStatus
    );
    long countByPaymentStatus(
            String paymentStatus
    );

    long countByPaidAtBetween(
            LocalDateTime start,
            LocalDateTime end
    );

    List<Billing> findByPaidAtBetween(
            LocalDateTime start,
            LocalDateTime end
    );
}