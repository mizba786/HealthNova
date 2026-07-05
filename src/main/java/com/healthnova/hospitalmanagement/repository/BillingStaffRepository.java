package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.BillingStaff;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillingStaffRepository
        extends JpaRepository<BillingStaff, Long> {

    BillingStaff findByStaffId(String staffId);

    BillingStaff findByEmail(String email);
}