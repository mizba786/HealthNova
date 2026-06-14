package com.healthnova.hospitalmanagement.controller;
import java.util.List;
import com.healthnova.hospitalmanagement.entity.Appointment;
import com.healthnova.hospitalmanagement.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.healthnova.hospitalmanagement.dto.AppointmentDashboardResponse;
import java.time.LocalDate;
@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping
    public Appointment createAppointment(
            @RequestBody Appointment appointment) {

        return appointmentService.saveAppointment(appointment);
    }

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    @GetMapping("/{id}")
    public Appointment getAppointmentById(
            @PathVariable Long id) {

        return appointmentService.getAppointmentById(id);
    }

    @PutMapping("/{id}")
    public Appointment updateAppointment(
            @PathVariable Long id,
            @RequestBody Appointment appointment) {

        return appointmentService.updateAppointment(id, appointment);
    }

    @DeleteMapping("/{id}")
    public String deleteAppointment(
            @PathVariable Long id) {

        appointmentService.deleteAppointment(id);

        return "Appointment deleted successfully";
    }

    @GetMapping("/search/patient")
    public List<Appointment> searchByPatientName(
            @RequestParam String patientName) {

        return appointmentService.searchByPatientName(patientName);
    }

    @GetMapping("/search/doctor")
    public List<Appointment> searchByDoctorName(
            @RequestParam String doctorName) {

        return appointmentService.searchByDoctorName(doctorName);
    }

    @GetMapping("/search/appointment")
    public List<Appointment> searchByAppointmentId(
            @RequestParam String appointmentId) {

        return appointmentService.searchByAppointmentId(appointmentId);
    }
    @GetMapping("/dashboard")
    public AppointmentDashboardResponse getDashboard() {

        return appointmentService.getDashboardData();
    }
    @GetMapping("/status")
    public List<Appointment> searchByStatus(
            @RequestParam String status) {

        return appointmentService.searchByStatus(status);
    }
    @GetMapping("/date")
    public List<Appointment> searchByDate(
            @RequestParam LocalDate date) {

        return appointmentService.searchByDate(date);
    }
}