package com.healthnova.hospitalmanagement.controller;
import java.time.LocalDate;
import com.healthnova.hospitalmanagement.entity.Appointment;
import com.healthnova.hospitalmanagement.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.healthnova.hospitalmanagement.dto.CreateAppointmentRequest;
@RestController
@RequestMapping("/api/appointments")
@CrossOrigin("*")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    // BOOK APPOINTMENT

    // GET ALL APPOINTMENTS
    @GetMapping
    public ResponseEntity<?> getAllAppointments() {

        return ResponseEntity.ok(
                appointmentService.getAllAppointments()
        );
    }

    // SEARCH APPOINTMENT
    @GetMapping("/{appointmentId}")
    public ResponseEntity<?> getAppointment(
            @PathVariable String appointmentId) {

        try {

            return ResponseEntity.ok(
                    appointmentService.getAppointmentById(
                            appointmentId
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PutMapping("/cancel/{appointmentId}")
    public ResponseEntity<?> cancelAppointment(
            @PathVariable String appointmentId) {

        try {

            return ResponseEntity.ok(
                    appointmentService.cancelAppointment(
                            appointmentId
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PutMapping("/complete/{appointmentId}")
    public ResponseEntity<?> completeAppointment(
            @PathVariable String appointmentId) {

        try {

            return ResponseEntity.ok(
                    appointmentService.completeAppointment(
                            appointmentId
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<?> getPatientAppointments(
            @PathVariable String patientId) {

        return ResponseEntity.ok(
                appointmentService
                        .getAppointmentsByPatientId(
                                patientId
                        )
        );
    }
    @GetMapping("/departments")
    public ResponseEntity<?> getActiveDepartments() {

        return ResponseEntity.ok(
                appointmentService.getActiveDepartments()
        );
    }
    @GetMapping("/doctors/{department}")
    public ResponseEntity<?> getDoctorsByDepartment(
            @PathVariable String department) {

        return ResponseEntity.ok(
                appointmentService.getDoctorsByDepartment(
                        department
                )
        );
    }
    @GetMapping("/slots/{doctorId}")
    public ResponseEntity<?> getAvailableSlots(
            @PathVariable String doctorId,
            @RequestParam LocalDate appointmentDate) {

        return ResponseEntity.ok(
                appointmentService.getAvailableTimeSlots(
                        doctorId,
                        appointmentDate
                )
        );
    }
    @PostMapping("/book")
    public ResponseEntity<?> bookAppointmentFromReceptionist(
            @RequestBody CreateAppointmentRequest request) {

        try {

            return ResponseEntity.ok(
                    appointmentService.bookAppointmentFromReceptionist(request)
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @PutMapping("/{appointmentId}")
    public ResponseEntity<?> updateAppointment(
            @PathVariable String appointmentId,
            @RequestBody CreateAppointmentRequest request) {

        try {
            return ResponseEntity.ok(
                    appointmentService.updateAppointment(
                            appointmentId,
                            request
                    )
            );
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}