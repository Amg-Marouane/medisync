package com.medisync.doctor;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<DoctorProfile, Long> {
    List<DoctorProfile> findBySpecialtyContainingIgnoreCaseOrLocationContainingIgnoreCase(
            String specialty,
            String location
    );
}
