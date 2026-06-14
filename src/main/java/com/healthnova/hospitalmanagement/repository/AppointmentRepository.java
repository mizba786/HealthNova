package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatientNameContainingIgnoreCase(String patientName);

    List<Appointment> findByDoctorNameContainingIgnoreCase(String doctorName);

    List<Appointment> findByAppointmentIdContainingIgnoreCase(String appointmentId);
    List<Appointment> findByStatus(String status);
    long countByStatus(String status);

    long countByAppointmentDate(LocalDate appointmentDate);
}