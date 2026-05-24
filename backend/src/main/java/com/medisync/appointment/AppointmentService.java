package com.medisync.appointment;

import com.medisync.appointment.dto.AppointmentDto;
import com.medisync.appointment.dto.CreateAppointmentRequest;
import com.medisync.doctor.DoctorRepository;
import com.medisync.user.User;
import com.medisync.user.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AppointmentService {
    private final AppointmentRepository appointments;
    private final DoctorRepository doctors;
    private final UserRepository users;

    public AppointmentService(AppointmentRepository appointments, DoctorRepository doctors, UserRepository users) {
        this.appointments = appointments;
        this.doctors = doctors;
        this.users = users;
    }

    public AppointmentDto create(String patientEmail, CreateAppointmentRequest request) {
        User patient = users.findByEmail(patientEmail).orElseThrow();
        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctors.findById(request.doctorId()).orElseThrow());
        appointment.setStartsAt(request.startsAt());
        appointment.setDurationMinutes(request.durationMinutes());
        appointment.setReason(request.reason());
        appointment.setStatus(AppointmentStatus.CONFIRMED);
        return AppointmentDto.from(appointments.save(appointment));
    }

    public List<AppointmentDto> forPatient(String email) {
        return appointments.findByPatientEmailOrderByStartsAtDesc(email).stream().map(AppointmentDto::from).toList();
    }

    public List<AppointmentDto> forDoctor(String email) {
        return appointments.findByDoctorUserEmailOrderByStartsAtDesc(email).stream().map(AppointmentDto::from).toList();
    }
}
