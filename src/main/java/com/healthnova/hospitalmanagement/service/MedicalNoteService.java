package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.entity.MedicalNote;
import com.healthnova.hospitalmanagement.repository.MedicalNoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.healthnova.hospitalmanagement.dto.CreateMedicalNoteRequest;
import java.time.LocalDateTime;
import java.util.List;
import com.healthnova.hospitalmanagement.entity.Appointment;
import com.healthnova.hospitalmanagement.repository.AppointmentRepository;
@Service
public class MedicalNoteService {

    @Autowired
    private MedicalNoteRepository medicalNoteRepository;
    @Autowired
    private AppointmentRepository appointmentRepository;
    // Create Medical Note
    // Create Medical Note
    public MedicalNote createMedicalNote(
            CreateMedicalNoteRequest request) {

        Appointment appointment =
                appointmentRepository.findByAppointmentId(
                        request.getAppointmentId()
                );

        if (appointment == null) {

            throw new RuntimeException(
                    "Appointment Not Found"
            );
        }

        if (!"COMPLETED".equals(
                appointment.getStatus())) {

            throw new RuntimeException(
                    "Medical Note Can Be Added Only After Appointment Is Completed"
            );
        }

        MedicalNote existingNote =
                medicalNoteRepository.findByAppointmentId(
                        request.getAppointmentId()
                );

        if (existingNote != null) {

            throw new RuntimeException(
                    "Medical Note Already Exists For This Appointment"
            );
        }

        MedicalNote medicalNote =
                new MedicalNote();

        long count =
                medicalNoteRepository.count();

        medicalNote.setNoteId(
                "NOTE" + String.format("%04d",
                        count + 1)
        );

        medicalNote.setAppointmentId(
                appointment.getAppointmentId()
        );

        medicalNote.setPatientId(
                appointment.getPatientId()
        );

        medicalNote.setPatientName(
                appointment.getPatientName()
        );

        medicalNote.setDoctorName(
                appointment.getDoctorName()
        );

        medicalNote.setChiefComplaint(
                request.getChiefComplaint()
        );

        medicalNote.setVitals(
                request.getVitals()
        );

        medicalNote.setExamination(
                request.getExamination()
        );

        medicalNote.setAssessment(
                request.getAssessment()
        );

        medicalNote.setPlan(
                request.getPlan()
        );

        medicalNote.setCreatedAt(
                LocalDateTime.now()
        );

        return medicalNoteRepository.save(
                medicalNote
        );
    }
    // Get All Medical Notes
    public List<MedicalNote> getAllMedicalNotes() {

        return medicalNoteRepository.findAll();
    }

    // Get Medical Note by Note ID
    public MedicalNote getMedicalNote(
            String noteId) {

        MedicalNote medicalNote =
                medicalNoteRepository.findByNoteId(
                        noteId
                );

        if (medicalNote == null) {

            throw new RuntimeException(
                    "Medical Note Not Found"
            );
        }

        return medicalNote;
    }

    // Get Patient Medical Notes
    public List<MedicalNote> getPatientMedicalNotes(
            String patientId) {

        return medicalNoteRepository
                .findByPatientId(patientId);
    }

    // Get Doctor Medical Notes
    public List<MedicalNote> getDoctorMedicalNotes(
            String doctorName) {

        return medicalNoteRepository
                .findByDoctorName(doctorName);
    }
}