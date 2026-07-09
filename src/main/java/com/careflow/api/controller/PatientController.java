package com.careflow.api.controller;

import com.careflow.api.common.ApiResponse;
import com.careflow.api.dto.PatientRequest;
import com.careflow.api.entity.Patient;
import com.careflow.api.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Patient>> createPatient(
            @Valid @RequestBody PatientRequest request) {

        Patient patient = patientService.createPatient(request);

        ApiResponse<Patient> response =
                new ApiResponse<>(true, "Patient created successfully", patient);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Patient>> getPatient(@PathVariable Long id) {

        Patient patient = patientService.getPatient(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Patient fetched successfully", patient)
        );
    }
}