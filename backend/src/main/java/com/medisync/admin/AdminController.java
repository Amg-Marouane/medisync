package com.medisync.admin;

import com.medisync.appointment.AppointmentRepository;
import com.medisync.doctor.DoctorRepository;
import com.medisync.user.UserRepository;
import com.medisync.user.UserSummary;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final UserRepository users;
    private final DoctorRepository doctors;
    private final AppointmentRepository appointments;

    public AdminController(UserRepository users, DoctorRepository doctors, AppointmentRepository appointments) {
        this.users = users;
        this.doctors = doctors;
        this.appointments = appointments;
    }

    @GetMapping("/users")
    List<UserSummary> users() {
        return users.findAll().stream().map(UserSummary::from).toList();
    }

    @GetMapping("/dashboard")
    DashboardStats dashboard() {
        return new DashboardStats(users.count(), doctors.count(), appointments.count());
    }

    public record DashboardStats(long users, long doctors, long appointments) {
    }
}
