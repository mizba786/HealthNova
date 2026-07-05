package com.healthnova.hospitalmanagement.controller;
import com.healthnova.hospitalmanagement.dto.CreateMedicalNoteRequest;
import com.healthnova.hospitalmanagement.entity.MedicalNote;
import com.healthnova.hospitalmanagement.service.MedicalNoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/medical-notes")
@CrossOrigin("*")
public class MedicalNoteController {

    @Autowired
    private MedicalNoteService medicalNoteService;

    // Create Medical Note
    @PostMapping
    public ResponseEntity<?> createMedicalNote(
            @RequestBody CreateMedicalNoteRequest request) {

        try {

            return ResponseEntity.ok(
                    medicalNoteService.createMedicalNote(request)
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // Get All Medical Notes
    @GetMapping
    public ResponseEntity<?> getAllMedicalNotes() {

        return ResponseEntity.ok(
                medicalNoteService.getAllMedicalNotes()
        );
    }

    // Get Medical Note By Note ID
    @GetMapping("/{noteId}")
    public ResponseEntity<?> getMedicalNote(
            @PathVariable String noteId) {

        return ResponseEntity.ok(
                medicalNoteService.getMedicalNote(
                        noteId
                )
        );
    }

    // Get Patient Medical Notes
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<?> getPatientMedicalNotes(
            @PathVariable String patientId) {

        return ResponseEntity.ok(
                medicalNoteService.getPatientMedicalNotes(
                        patientId
                )
        );
    }

    // Get Doctor Medical Notes
    @GetMapping("/doctor/{doctorName}")
    public ResponseEntity<?> getDoctorMedicalNotes(
            @PathVariable String doctorName) {

        return ResponseEntity.ok(
                medicalNoteService.getDoctorMedicalNotes(
                        doctorName
                )
        );
    }
}