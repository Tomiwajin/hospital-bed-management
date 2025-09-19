package com.hospital.bed_management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "patients")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Patient name is required")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Medical record number is required")
    @Column(name = "medical_record_number", nullable = false, unique = true)
    private String medicalRecordNumber;

    @NotNull(message = "Admission date is required")
    @Column(name = "admission_date", nullable = false)
    private LocalDateTime admissionDate;

    @Column(name = "medical_condition")
    private String condition;

    @Column(name = "discharge_date")
    private LocalDateTime dischargeDate;

    // Default Constructor
    public Patient() {
    }

    public Patient(String name, String medicalRecordNumber, String condition) {
        this.name = name;
        this.medicalRecordNumber = medicalRecordNumber;
        this.admissionDate = LocalDateTime.now();
        this.condition = condition;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMedicalRecordNumber() {
        return medicalRecordNumber;
    }

    public void setMedicalRecordNumber(String medicalRecordNumber) {
        this.medicalRecordNumber = medicalRecordNumber;
    }

    public LocalDateTime getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(LocalDateTime admissionDate) {
        this.admissionDate = admissionDate;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    @PrePersist
    protected void onCreate() {
        if (admissionDate == null) {
            admissionDate = LocalDateTime.now();
        }
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", medicalRecordNumber='" + medicalRecordNumber + '\'' +
                ", admissionDate=" + admissionDate +
                ", medicalCondition='" + condition + '\'' +
                ", dischargeDate=" + dischargeDate +
                '}';
    }

}
