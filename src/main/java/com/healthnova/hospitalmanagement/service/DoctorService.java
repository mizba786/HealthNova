package com.healthnova.hospitalmanagement.service;
import com.healthnova.hospitalmanagement.entity.Appointment;
import java.util.List;
import com.healthnova.hospitalmanagement.dto.DoctorDashboardResponse;
import com.healthnova.hospitalmanagement.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.healthnova.hospitalmanagement.entity.Patient;
import com.healthnova.hospitalmanagement.repository.PatientRepository;

import java.util.ArrayList;
import java.util.List;

import java.time.LocalDate;

@Service
public class DoctorService {

    @Autowired
    private AppointmentRepository appointmentRepository;
    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private PatientService patientService;
    public DoctorDashboardResponse getDashboard(
            String doctorName) {

        long todayAppointments =
                appointmentRepository
                        .countByDoctorNameAndAppointmentDate(
                                doctorName,
                                LocalDate.now()
                        );

        long upcomingAppointments =
                appointmentRepository
                        .countByDoctorNameAndAppointmentDateAfter(
                                doctorName,
                                LocalDate.now()
                        );

        long completedAppointments =
                appointmentRepository
                        .countByDoctorNameAndStatus(
                                doctorName,
                                "COMPLETED"
                        );

        long cancelledAppointments =
                appointmentRepository
                        .countByDoctorNameAndStatus(
                                doctorName,
                                "CANCELLED"
                        );

        long totalPatientsTreated =
                completedAppointments;

        return new DoctorDashboardResponse(
                todayAppointments,
                upcomingAppointments,
                completedAppointments,
                cancelledAppointments,
                totalPatientsTreated
        );
    }
    public List<Appointment> getMyAppointments(
            String doctorName) {

        return appointmentRepository
                .findByDoctorName(
                        doctorName
                );
    }
    public List<Patient> getMyPatients(
            String doctorName) {

        List<Appointment> appointments =
                appointmentRepository
                        .findDistinctByDoctorName(
                                doctorName
                        );

        List<Patient> patients =
                new ArrayList<>();

        List<String> patientIds =
                new ArrayList<>();

        for (Appointment appointment : appointments) {

            if (!patientIds.contains(
                    appointment.getPatientId())) {

                Patient patient =
                        patientRepository.findByPatientId(
                                appointment.getPatientId()
                        );

                if (patient != null) {

                    patients.add(patient);

                    patientIds.add(
                            appointment.getPatientId()
                    );
                }
            }
        }

        return patients;
    }
    public Object getPatientProfile(
            String patientId) {

        return patientService
                .getPatientProfile(
                        patientId
                );
    }
}