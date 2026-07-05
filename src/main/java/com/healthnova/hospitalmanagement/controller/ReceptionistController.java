package com.healthnova.hospitalmanagement.controller;
import com.healthnova.hospitalmanagement.dto.ReceptionistDashboardResponse;
import com.healthnova.hospitalmanagement.service.ReceptionistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/receptionist")
@CrossOrigin("*")
public class ReceptionistController {

    @Autowired
    private ReceptionistService receptionistService;

    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboard() {

        try {

            return ResponseEntity.ok(
                    receptionistService.getDashboard()
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
}