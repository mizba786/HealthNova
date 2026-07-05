package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.DoctorSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorScheduleRepository
        extends JpaRepository<DoctorSchedule, Long> {
    DoctorSchedule findByDoctorId(String doctorId);
    DoctorSchedule findByScheduleId(
            String scheduleId
    );




}