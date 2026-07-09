package com.careflow.api.repository;

import com.careflow.api.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findByPatientCode(String patientCode);

    Optional<Patient> findByMobile(String mobile);

    boolean existsByMobile(String mobile);
}