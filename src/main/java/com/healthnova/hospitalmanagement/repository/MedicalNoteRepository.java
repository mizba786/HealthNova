package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.MedicalNote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MedicalNoteRepository
        extends JpaRepository<MedicalNote, Long> {

    MedicalNote findByNoteId(
            String noteId
    );

    List<MedicalNote> findByPatientId(
            String patientId
    );

    List<MedicalNote> findByDoctorName(
            String doctorName
    );
    MedicalNote findByAppointmentId(
            String appointmentId
    );

}