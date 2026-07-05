package com.healthnova.hospitalmanagement.service;
import com.healthnova.hospitalmanagement.repository.AppointmentRepository;
import com.healthnova.hospitalmanagement.dto.ReceptionistDashboardResponse;
import com.healthnova.hospitalmanagement.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import com.healthnova.hospitalmanagement.repository.BillingRepository;
@Service
public class ReceptionistService {

    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private AppointmentRepository appointmentRepository;
    @Autowired
    private BillingRepository billingRepository;
    public ReceptionistDashboardResponse getDashboard() {

        long totalPatients =
                patientRepository.count();

        long malePatients =
                patientRepository.countByGender("Male");

        long femalePatients =
                patientRepository.countByGender("Female");

        LocalDate today = LocalDate.now();

        long newPatientsToday =
                patientRepository.countByRegisteredAtBetween(
                        today.atStartOfDay(),
                        today.plusDays(1).atStartOfDay()
                );


        long todayAppointments =
                appointmentRepository.countByAppointmentDate(
                        java.time.LocalDate.now()
                );

        long upcomingAppointments =
                appointmentRepository.countByAppointmentDateAfter(
                        java.time.LocalDate.now()
                );
        long completedAppointments =
                appointmentRepository.countByStatus(
                        "COMPLETED"
                );

        long cancelledAppointments =
                appointmentRepository.countByStatus(
                        "CANCELLED"
                );

        return new ReceptionistDashboardResponse(
                totalPatients,
                malePatients,
                femalePatients,
                newPatientsToday,
                todayAppointments,
                upcomingAppointments,
                completedAppointments,
                cancelledAppointments,
                billingRepository.countByPaymentStatus("PENDING"),
                patientRepository.findTop5ByOrderByRegisteredAtDesc()
        );
    }
}