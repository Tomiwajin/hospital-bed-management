package com.hospital.bed_management.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.bed_management.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    List<Patient> findByName(String name);

    Optional<Patient> findByMedicalRecordNumber(String medicalRecordNumber);

    List<Patient> findByCondition(String condition);

    List<Patient> findByAdmissionDate(LocalDateTime admissionDate);

    List<Patient> findByNameIgnoreCase(String name);

    List<Patient> findByNameContainingIgnoreCase(String name);

    List<Patient> findByConditionContainingIgnoreCase(String name);

}
