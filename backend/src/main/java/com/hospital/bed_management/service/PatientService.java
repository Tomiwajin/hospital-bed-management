package com.hospital.bed_management.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.bed_management.entity.Patient;
import com.hospital.bed_management.repository.PatientRepository;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    @Autowired
    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<Patient> getPatients() {
        return this.patientRepository.findAll();
    }

    public Optional<Patient> getPatientById(Long id) {
        return patientRepository.findById(id);
    }

    public List<Patient> getPatientsByAdmissionDate(LocalDateTime admissionDate) {
        return patientRepository.findByAdmissionDate(admissionDate);
    }

    public List<Patient> getPatientsByName(String name) {
        return this.patientRepository.findByNameIgnoreCase(name);
    }

    public Optional<Patient> getPatientByMedicalRecordNumber(String medicalRecordNumber) {
        return this.patientRepository.findByMedicalRecordNumber(medicalRecordNumber);
    }

    public List<Patient> getPatientsByCondition(String condition) {
        return this.patientRepository.findByCondition(condition);
    }

    public List<Patient> searchPatientsByName(String partialName) {
        return patientRepository.findByNameContainingIgnoreCase(partialName);
    }

    public Patient addPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public Patient updatePatient(Patient updatePatient) {
        return patientRepository.save(updatePatient);
    }

    public void deletePatient(Long patientId) {
        patientRepository.deleteById(patientId);
    }

    public void deletePatient(Patient deletePatient) {
        patientRepository.delete(deletePatient);
    }
}