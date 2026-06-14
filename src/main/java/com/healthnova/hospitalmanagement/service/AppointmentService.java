package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.entity.Appointment;
import com.healthnova.hospitalmanagement.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.healthnova.hospitalmanagement.dto.AppointmentDashboardResponse;
import java.time.LocalDate;
import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    public Appointment saveAppointment(Appointment appointment) {

        if (appointmentRepository
                .existsByDoctorIdAndAppointmentDateAndAppointmentTime(
                        appointment.getDoctorId(),
                        appointment.getAppointmentDate(),
                        appointment.getAppointmentTime())) {

            throw new RuntimeException("Slot already booked");
        }

        return appointmentRepository.save(appointment);
    }
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id).orElse(null);
    }

    public Appointment updateAppointment(Long id, Appointment appointment) {

        Appointment existingAppointment =
                appointmentRepository.findById(id).orElse(null);

        if (existingAppointment == null) {
            return null;
        }

        existingAppointment.setAppointmentId(
                appointment.getAppointmentId());

        existingAppointment.setPatientId(
                appointment.getPatientId());

        existingAppointment.setPatientName(
                appointment.getPatientName());

        existingAppointment.setDoctorId(
                appointment.getDoctorId());

        existingAppointment.setDoctorName(
                appointment.getDoctorName());

        existingAppointment.setAppointmentDate(
                appointment.getAppointmentDate());

        existingAppointment.setAppointmentTime(
                appointment.getAppointmentTime());

        existingAppointment.setReason(
                appointment.getReason());

        existingAppointment.setStatus(
                appointment.getStatus());

        return appointmentRepository.save(existingAppointment);
    }

    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }

    public List<Appointment> searchByPatientName(String patientName) {
        return appointmentRepository
                .findByPatientNameContainingIgnoreCase(patientName);
    }

    public List<Appointment> searchByDoctorName(String doctorName) {
        return appointmentRepository
                .findByDoctorNameContainingIgnoreCase(doctorName);
    }

    public List<Appointment> searchByAppointmentId(String appointmentId) {
        return appointmentRepository
                .findByAppointmentIdContainingIgnoreCase(appointmentId);
    }
    public AppointmentDashboardResponse getDashboardData() {

        AppointmentDashboardResponse response =
                new AppointmentDashboardResponse();

        response.setTotalAppointments(
                appointmentRepository.count());

        response.setPendingAppointments(
                appointmentRepository.countByStatus("PENDING"));

        response.setConfirmedAppointments(
                appointmentRepository.countByStatus("CONFIRMED"));

        response.setInProgressAppointments(
                appointmentRepository.countByStatus("IN_PROGRESS"));

        response.setCompletedAppointments(
                appointmentRepository.countByStatus("COMPLETED"));

        response.setCancelledAppointments(
                appointmentRepository.countByStatus("CANCELLED"));

        response.setTodayAppointments(
                appointmentRepository.countByAppointmentDate(
                        LocalDate.now()));

        return response;
    }
    public List<Appointment> searchByStatus(String status) {
        return appointmentRepository.findByStatus(status);
    }
    public List<Appointment> searchByDate(LocalDate appointmentDate) {
        return appointmentRepository.findByAppointmentDate(appointmentDate);
    }
}