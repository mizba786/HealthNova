package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Long> {

    Appointment findByAppointmentId(
            String appointmentId
    );

    long countByAppointmentDate(
            LocalDate appointmentDate
    );

    long countByAppointmentDateAfter(
            LocalDate appointmentDate
    );

    List<Appointment> findByPatientId(
            String patientId
    );
    List<Appointment> findByDoctorName(
            String doctorName
    );
    List<Appointment> findDistinctByDoctorName(
            String doctorName
    );
    long countByDoctorNameAndAppointmentDate(
            String doctorName,
            LocalDate appointmentDate
    );

    long countByDoctorNameAndAppointmentDateAfter(
            String doctorName,
            LocalDate appointmentDate
    );

    long countByDoctorNameAndStatus(
            String doctorName,
            String status
    );
    List<Appointment> findByDoctorIdAndAppointmentDate(
            String doctorId,
            LocalDate appointmentDate
    );
    long countByStatus(String status);

    long countByStatusAndAppointmentDate(
            String status,
            LocalDate appointmentDate
    );

}