package com.medisync.appointment;

import com.medisync.appointment.dto.AppointmentDto;
import com.medisync.appointment.dto.CreateAppointmentRequest;
import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('PATIENT') or hasRole('SECRETARY')")
    AppointmentDto create(@Valid @RequestBody CreateAppointmentRequest request, Principal principal) {
        return appointmentService.create(principal.getName(), request);
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('PATIENT')")
    List<AppointmentDto> myAppointments(Principal principal) {
        return appointmentService.forPatient(principal.getName());
    }

    @GetMapping("/doctor/me")
    @PreAuthorize("hasRole('DOCTOR')")
    List<AppointmentDto> doctorPlanning(Principal principal) {
        return appointmentService.forDoctor(principal.getName());
    }
}
