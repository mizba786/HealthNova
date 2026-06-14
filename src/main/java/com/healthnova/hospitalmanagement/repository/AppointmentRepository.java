package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatientNameContainingIgnoreCase(String patientName);

    List<Appointment> findByDoctorNameContainingIgnoreCase(String doctorName);

    List<Appointment> findByAppointmentIdContainingIgnoreCase(String appointmentId);

    List<Appointment> findByStatus(String status);

    List<Appointment> findByAppointmentDate(LocalDate appointmentDate);

    long countByStatus(String status);

    long countByAppointmentDate(LocalDate appointmentDate);

    boolean existsByDoctorIdAndAppointmentDateAndAppointmentTime(
            String doctorId,
            LocalDate appointmentDate,
            LocalTime appointmentTime);
}