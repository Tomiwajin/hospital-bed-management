package com.hospital.bed_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.bed_management.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {

}
