package com.hospital.bed_management.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "bed_assignment")
public class BedAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Patient is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @NotNull(message = "Bed is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bed_id", nullable = false)
    private Bed bed;

    @NotNull(message = "Assignment date is required")
    @Column(name = "assignment_date", nullable = false)
    private LocalDateTime assignmentDate;

    @Column(name = "discharge_date", nullable = false)
    private LocalDateTime dischargeDate;

    @NotBlank(message = "Assigned by is required")
    @Column(name = "assigned_by", nullable = false)
    private String assignedBy;

    @Column(name = "discharged_by", nullable = false)
    private String dischargedBy;

    // Default Constructor
    public BedAssignment() {
    }

    public BedAssignment(Patient patient, Bed bed, String assignedBy) {
        this.patient = patient;
        this.bed = bed;
        this.assignmentDate = LocalDateTime.now();
        this.assignedBy = assignedBy;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Bed getBed() {
        return bed;
    }

    public void setBed(Bed bed) {
        this.bed = bed;
    }

    public LocalDateTime getAssignmentDate() {
        return assignmentDate;
    }

    public void setAssignmentDate(LocalDateTime assignmentDate) {
        this.assignmentDate = assignmentDate;
    }

    public LocalDateTime getDischargeDate() {
        return dischargeDate;
    }

    public void setDischargeDate(LocalDateTime dischargeDate) {
        this.dischargeDate = dischargeDate;
    }

    public String getAssignedBy() {
        return assignedBy;
    }

    public void setAssignedBy(String assignedBy) {
        this.assignedBy = assignedBy;
    }

    public String getDischargedBy() {
        return dischargedBy;
    }

    public void setDischargedBy(String dischargedBy) {
        this.dischargedBy = dischargedBy;
    }

    // Patient Still Admiited
    public boolean isActive() {
        return dischargeDate == null;
    }

    // Patient Discharged
    public boolean isCompleted() {
        return dischargeDate != null;
    }

    @Override
    public String toString() {
        return "BedAssignment{" +
                "id=" + id +
                ", patient=" + (patient != null ? patient.getName() : "null") +
                ", bed=" + (bed != null ? bed.getBedNumber() : "null") +
                ", assignmentDate=" + assignmentDate +
                ", dischargeDate=" + dischargeDate +
                ", assignedBy='" + assignedBy + '\'' +
                '}';
    }

}
