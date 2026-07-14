package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.entity.DoctorSchedule;
import com.healthnova.hospitalmanagement.service.DoctorScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/doctor-schedules")
@CrossOrigin("*")
public class DoctorScheduleController {

    @Autowired
    private DoctorScheduleService doctorScheduleService;

    // Create Doctor Schedule
    @PostMapping
    public ResponseEntity<?> createSchedule(
            @RequestBody DoctorSchedule schedule) {

        try {

            return ResponseEntity.ok(
                    doctorScheduleService.createSchedule(schedule)
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // View All Doctor Schedules
    @GetMapping
    public ResponseEntity<?> getAllSchedules() {

        return ResponseEntity.ok(
                doctorScheduleService.getAllSchedules()
        );
    }

    // View Schedule by Schedule ID
    @GetMapping("/{scheduleId}")
    public ResponseEntity<?> getSchedule(
            @PathVariable String scheduleId) {

        try {

            return ResponseEntity.ok(
                    doctorScheduleService.getSchedule(
                            scheduleId
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // View Schedule by Doctor ID
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<?> getDoctorSchedule(
            @PathVariable String doctorId) {

        try {

            return ResponseEntity.ok(
                    doctorScheduleService.getDoctorSchedule(
                            doctorId
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @GetMapping("/my-schedule")
    public ResponseEntity<?> mySchedule() {

        return ResponseEntity.ok(
                doctorScheduleService.getMySchedule()
        );
    }

}