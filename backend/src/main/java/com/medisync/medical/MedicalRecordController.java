package com.medisync.medical;

import com.medisync.medical.dto.CreateMedicalRecordRequest;
import com.medisync.medical.dto.MedicalRecordDto;
import com.medisync.user.User;
import com.medisync.user.UserRepository;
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
@RequestMapping("/api/medical-records")
public class MedicalRecordController {
    private final MedicalRecordRepository records;
    private final UserRepository users;

    public MedicalRecordController(MedicalRecordRepository records, UserRepository users) {
        this.records = records;
        this.users = users;
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('PATIENT')")
    List<MedicalRecordDto> myRecords(Principal principal) {
        return records.findByPatientEmailOrderByCreatedAtDesc(principal.getName())
                .stream()
                .map(MedicalRecordDto::from)
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('DOCTOR')")
    MedicalRecordDto create(@Valid @RequestBody CreateMedicalRecordRequest request, Principal principal) {
        User doctor = users.findByEmail(principal.getName()).orElseThrow();
        User patient = users.findById(request.patientId()).orElseThrow();

        MedicalRecord record = new MedicalRecord();
        record.setDoctor(doctor);
        record.setPatient(patient);
        record.setReport(request.report());
        record.setPrescription(request.prescription());
        return MedicalRecordDto.from(records.save(record));
    }
}
