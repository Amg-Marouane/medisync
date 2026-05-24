package com.medisync.appointment;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByPatientEmailOrderByStartsAtDesc(String email);

    List<Appointment> findByDoctorUserEmailOrderByStartsAtDesc(String email);
}
