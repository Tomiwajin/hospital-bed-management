package com.hospital.bed_management.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.bed_management.entity.Bed;
import com.hospital.bed_management.entity.BedAssignment;
import com.hospital.bed_management.entity.BedStatus;
import com.hospital.bed_management.entity.Patient;
import com.hospital.bed_management.repository.BedAssignmentRepository;

@Service
public class BedAssignmentService {

    private final BedAssignmentRepository bedAssignmentRepository;
    private final BedService bedService;
    private final PatientService patientService;

    @Autowired
    public BedAssignmentService(BedAssignmentRepository bedAssignmentRepository,
            BedService bedService,
            PatientService patientService) {
        this.bedAssignmentRepository = bedAssignmentRepository;
        this.bedService = bedService;
        this.patientService = patientService;
    }

    public List<BedAssignment> getBedAssignments() {
        return this.bedAssignmentRepository.findAll();
    }

    public Optional<BedAssignment> getBedAssignmentById(Long id) {
        return bedAssignmentRepository.findById(id);
    }

    public List<BedAssignment> getByPatient(Patient patient) {
        return this.bedAssignmentRepository.findByPatient(patient);
    }

    public List<BedAssignment> getByBed(Bed bed) {
        return this.bedAssignmentRepository.findByBed(bed);
    }

    public List<BedAssignment> getByAssignmentDate(LocalDateTime assignmentDate) {
        return this.bedAssignmentRepository.findByAssignmentDate(assignmentDate);
    }

    public List<BedAssignment> getByDischargeDate(LocalDateTime dischargeDate) {
        return this.bedAssignmentRepository.findByDischargeDate(dischargeDate);
    }

    public List<BedAssignment> getByAssignedBy(String assignedBy) {
        return this.bedAssignmentRepository.findByAssignedBy(assignedBy);
    }

    public List<BedAssignment> getCurrentAssignments() {
        return this.bedAssignmentRepository.findByDischargeDateIsNull();
    }

    public BedAssignment assignBed(Long patientId, String department, String assignedBy) {
        Optional<Patient> patientOpt = patientService.getPatientById(patientId);
        if (!patientOpt.isPresent()) {
            throw new RuntimeException("Patient not found with id: " + patientId);
        }

        List<Bed> availableBeds = bedService.getAvailableBedsByDepartment(department);
        if (availableBeds.isEmpty()) {
            throw new RuntimeException("No available beds in department: " + department);
        }

        Bed assignedBed = availableBeds.get(0);
        bedService.updateBedStatus(assignedBed.getId(), BedStatus.OCCUPIED);

        BedAssignment assignment = new BedAssignment();
        assignment.setPatient(patientOpt.get());
        assignment.setBed(assignedBed);
        assignment.setAssignmentDate(LocalDateTime.now());
        assignment.setAssignedBy(assignedBy);

        return bedAssignmentRepository.save(assignment);
    }

    public BedAssignment dischargeBed(Long assignmentId, String dischargedBy) {
        Optional<BedAssignment> assignmentOpt = bedAssignmentRepository.findById(assignmentId);
        if (!assignmentOpt.isPresent()) {
            throw new RuntimeException("Assignment not found with id: " + assignmentId);
        }

        BedAssignment assignment = assignmentOpt.get();
        assignment.setDischargeDate(LocalDateTime.now());
        assignment.setDischargedBy(dischargedBy);

        bedService.updateBedStatus(assignment.getBed().getId(), BedStatus.AVAILABLE);

        return bedAssignmentRepository.save(assignment);
    }

    public BedAssignment addBedAssignment(BedAssignment bedAssignment) {
        return this.bedAssignmentRepository.save(bedAssignment);
    }

    public BedAssignment updateBedAssignment(BedAssignment bedAssignment) {
        return this.bedAssignmentRepository.save(bedAssignment);
    }

    public void deleteBedAssignment(Long assignmentId) {
        bedAssignmentRepository.deleteById(assignmentId);
    }

    public void deleteBedAssignment(BedAssignment bedAssignment) {
        this.bedAssignmentRepository.delete(bedAssignment);
    }
}