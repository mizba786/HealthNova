package com.healthnova.hospitalmanagement.service;
import java.time.DayOfWeek;
import com.healthnova.hospitalmanagement.entity.DoctorSchedule;
import com.healthnova.hospitalmanagement.repository.DoctorScheduleRepository;
import com.healthnova.hospitalmanagement.dto.CreateAppointmentRequest;
import com.healthnova.hospitalmanagement.entity.Appointment;
import com.healthnova.hospitalmanagement.entity.Department;
import com.healthnova.hospitalmanagement.entity.Doctor;
import com.healthnova.hospitalmanagement.entity.Patient;
import com.healthnova.hospitalmanagement.repository.AppointmentRepository;
import com.healthnova.hospitalmanagement.repository.DepartmentRepository;
import com.healthnova.hospitalmanagement.repository.DoctorRepository;
import com.healthnova.hospitalmanagement.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AppointmentService {
    @Autowired
    private DoctorScheduleRepository doctorScheduleRepository;
    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private PatientRepository patientRepository;

    // ============================
    // GET ALL APPOINTMENTS
    // ============================
    public List<Appointment> getAllAppointments() {

        return appointmentRepository.findAll();
    }

    // ============================
    // SEARCH APPOINTMENT
    // ============================
    public Appointment getAppointmentById(
            String appointmentId) {

        Appointment appointment =
                appointmentRepository.findByAppointmentId(
                        appointmentId
                );

        if (appointment == null) {

            throw new RuntimeException(
                    "Appointment Not Found"
            );
        }

        return appointment;
    }

    // ============================
    // CANCEL APPOINTMENT
    // ============================
    public Appointment cancelAppointment(
            String appointmentId) {

        Appointment appointment =
                appointmentRepository.findByAppointmentId(
                        appointmentId
                );

        if (appointment == null) {
            throw new RuntimeException(
                    "Appointment Not Found"
            );
        }

        appointment.setStatus("CANCELLED");

        return appointmentRepository.save(
                appointment
        );
    }

    // ============================
    // COMPLETE APPOINTMENT
    // ============================
    public Appointment completeAppointment(
            String appointmentId) {

        Appointment appointment =
                appointmentRepository.findByAppointmentId(
                        appointmentId
                );

        if (appointment == null) {
            throw new RuntimeException(
                    "Appointment Not Found"
            );
        }

        appointment.setStatus("COMPLETED");

        return appointmentRepository.save(
                appointment
        );
    }

    // ============================
    // GET PATIENT APPOINTMENTS
    // ============================
    public List<Appointment> getAppointmentsByPatientId(
            String patientId) {

        return appointmentRepository.findByPatientId(
                patientId
        );
    }

    // ============================
    // GET ACTIVE DEPARTMENTS
    // ============================
    public List<Department> getActiveDepartments() {

        return departmentRepository.findByStatus(
                "ACTIVE"
        );
    }

    // ============================
    // GET AVAILABLE DOCTORS
    // ============================
    public List<Doctor> getDoctorsByDepartment(
            String department) {

        return doctorRepository
                .findByDepartmentAndActiveTrueAndAvailability(
                        department,
                        "AVAILABLE"
                );
    }

    // ============================
    // GET AVAILABLE TIME SLOTS
    // ============================
    public List<LocalTime> getAvailableTimeSlots(
            String doctorId,
            LocalDate appointmentDate) {

        List<Appointment> appointments =
                appointmentRepository
                        .findByDoctorIdAndAppointmentDate(
                                doctorId,
                                appointmentDate
                        );

        List<LocalTime> bookedSlots =
                new ArrayList<>();

        for (Appointment appointment : appointments) {

            if (!"CANCELLED".equals(
                    appointment.getStatus())) {

                bookedSlots.add(
                        appointment.getAppointmentTime()
                );
            }
        }

        List<LocalTime> availableSlots =
                new ArrayList<>();

        DoctorSchedule schedule =
                doctorScheduleRepository.findByDoctorId(
                        doctorId
                );
        DayOfWeek appointmentDay =
                appointmentDate.getDayOfWeek();

        String workingDays =
                schedule.getWorkingDays().toUpperCase();

        if (!workingDays.contains(appointmentDay.name())) {

            return new ArrayList<>();
        }
        if (schedule == null) {

            throw new RuntimeException(
                    "Doctor Schedule Not Found"
            );
        }

        LocalTime start =
                schedule.getStartTime();

        LocalTime end =
                schedule.getEndTime();




        while (!start.isAfter(
                end.minusMinutes(
                        schedule.getConsultationDuration()
                ))) {

            if (!bookedSlots.contains(start)) {

                availableSlots.add(start);
            }

            start = start.plusMinutes(
                    schedule.getConsultationDuration()
            );
        }

        return availableSlots;
    }

    // ============================
    // BOOK APPOINTMENT
    // ============================
    public Appointment bookAppointmentFromReceptionist(
            CreateAppointmentRequest request) {

        Patient patient =
                patientRepository.findByPatientId(
                        request.getPatientId()
                );

        if (patient == null) {
            throw new RuntimeException(
                    "Patient Not Found"
            );
        }

        Doctor doctor =
                doctorRepository.findByDoctorId(
                        request.getDoctorId()
                );

        if (doctor == null) {
            throw new RuntimeException(
                    "Doctor Not Found"
            );
        }

        if (!doctor.isActive()) {
            throw new RuntimeException(
                    "Doctor is Inactive"
            );
        }

        if (!"AVAILABLE".equals(
                doctor.getAvailability())) {

            throw new RuntimeException(
                    "Doctor is Not Available"
            );
        }

        // Validate Date
        if (request.getAppointmentDate()
                .isBefore(LocalDate.now())) {

            throw new RuntimeException(
                    "Cannot book appointment for a past date."
            );
        }

        // Validate Time
        DoctorSchedule schedule =
                doctorScheduleRepository.findByDoctorId(
                        doctor.getDoctorId()
                );

        if (schedule == null) {

            throw new RuntimeException(
                    "Doctor Schedule Not Found"
            );
        }

        DayOfWeek appointmentDay =
                request.getAppointmentDate().getDayOfWeek();

        String workingDays =
                schedule.getWorkingDays().toUpperCase();

        if (!workingDays.contains(appointmentDay.name())) {

            throw new RuntimeException(
                    "Doctor Does Not Work On " + appointmentDay
            );
        }

        if (request.getAppointmentTime().isBefore(
                schedule.getStartTime())
                ||
                request.getAppointmentTime().isAfter(
                        schedule.getEndTime().minusMinutes(
                                schedule.getConsultationDuration()
                        ))) {

            throw new RuntimeException(
                    "Appointment Time Is Outside Doctor Working Hours"
            );
        }

        List<Appointment> appointments =
                appointmentRepository
                        .findByDoctorIdAndAppointmentDate(
                                doctor.getDoctorId(),
                                request.getAppointmentDate()
                        );

        for (Appointment appointment : appointments) {

            if (!"CANCELLED".equals(
                    appointment.getStatus())
                    &&
                    appointment.getAppointmentTime()
                            .equals(
                                    request.getAppointmentTime()
                            )) {

                throw new RuntimeException(
                        "Time Slot Already Booked"
                );
            }
        }

        Appointment appointment =
                new Appointment();

        long count =
                appointmentRepository.count();

        appointment.setAppointmentId(
                "APT" + String.format(
                        "%04d",
                        count + 1
                )
        );

        appointment.setPatientId(
                patient.getPatientId()
        );

        appointment.setPatientName(
                patient.getName()
        );

        appointment.setDoctorId(
                doctor.getDoctorId()
        );

        appointment.setDoctorName(
                doctor.getName()
        );
        appointment.setDepartment(
                doctor.getDepartment()
        );

        appointment.setAppointmentDate(
                request.getAppointmentDate()
        );

        appointment.setAppointmentTime(
                request.getAppointmentTime()
        );

        appointment.setReason(
                request.getReason()
        );

        appointment.setStatus(
                "BOOKED"
        );

        appointment.setCreatedAt(
                LocalDateTime.now()
        );

        return appointmentRepository.save(
                appointment
        );
    }
    public Appointment updateAppointment(
            String appointmentId,
            CreateAppointmentRequest request) {

        Appointment appointment =
                appointmentRepository.findByAppointmentId(
                        appointmentId
                );

        if (appointment == null) {
            throw new RuntimeException("Appointment Not Found");
        }

        Doctor doctor =
                doctorRepository.findByDoctorId(
                        request.getDoctorId()
                );

        appointment.setDoctorId(
                doctor.getDoctorId()
        );

        appointment.setDoctorName(
                doctor.getName()
        );

        appointment.setDepartment(
                doctor.getDepartment()
        );

        appointment.setAppointmentDate(
                request.getAppointmentDate()
        );

        appointment.setAppointmentTime(
                request.getAppointmentTime()
        );

        appointment.setReason(
                request.getReason()
        );

        return appointmentRepository.save(
                appointment
        );
    }
}