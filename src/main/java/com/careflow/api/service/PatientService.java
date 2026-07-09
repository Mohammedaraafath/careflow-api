package com.careflow.api.service;

import com.careflow.api.dto.PatientRequest;
import com.careflow.api.entity.Patient;

import java.util.List;

public interface PatientService {

    Patient createPatient(PatientRequest request);

    List<Patient> getAllPatients();

    Patient getPatient(Long id);
}