package com.healthnova.hospitalmanagement.service;
import com.healthnova.hospitalmanagement.entity.User;
import com.healthnova.hospitalmanagement.entity.DoctorSchedule;
import com.healthnova.hospitalmanagement.repository.DoctorScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.healthnova.hospitalmanagement.entity.Doctor;
import com.healthnova.hospitalmanagement.repository.DoctorRepository;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DoctorScheduleService {

    @Autowired
    private DoctorScheduleRepository doctorScheduleRepository;
    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private UserService userService;
    // Create Doctor Schedule
    public DoctorSchedule createSchedule(DoctorSchedule schedule) {

        long count = doctorScheduleRepository.count();

        String scheduleId =
                "SCH" + String.format("%04d", count + 1);

        schedule.setScheduleId(scheduleId);

        schedule.setCreatedAt(LocalDateTime.now());

        return doctorScheduleRepository.save(schedule);
    }

    // View All Schedules
    public List<DoctorSchedule> getAllSchedules() {

        return doctorScheduleRepository.findAll();
    }

    // View Schedule by Schedule ID
    public DoctorSchedule getSchedule(
            String scheduleId) {

        DoctorSchedule schedule =
                doctorScheduleRepository.findByScheduleId(
                        scheduleId
                );

        if (schedule == null) {

            throw new RuntimeException(
                    "Doctor Schedule Not Found"
            );
        }

        return schedule;
    }

    // View Doctor Schedule
    public DoctorSchedule getDoctorSchedule(
            String doctorId) {

        DoctorSchedule schedule =
                doctorScheduleRepository.findByDoctorId(
                        doctorId
                );

        if (schedule == null) {

            throw new RuntimeException(
                    "Doctor Schedule Not Found"
            );
        }

        return schedule;
    }
    public DoctorSchedule getMySchedule() {

        User user = userService.getLoggedInUser();

        Doctor doctor = doctorRepository.findByEmail(user.getEmail());

        if (doctor == null) {
            throw new RuntimeException("Doctor Not Found");
        }

        DoctorSchedule schedule =
                doctorScheduleRepository.findByDoctorId(
                        doctor.getDoctorId()
                );

        if (schedule == null) {
            throw new RuntimeException("Schedule Not Found");
        }

        return schedule;
    }

    // Available Doctors

}