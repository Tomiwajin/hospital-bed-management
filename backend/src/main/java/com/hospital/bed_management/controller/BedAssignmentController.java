package com.hospital.bed_management.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hospital.bed_management.entity.BedAssignment;
import com.hospital.bed_management.service.BedAssignmentService;

@RestController
@RequestMapping("/api/v1/assignments")
@CrossOrigin(origins = "*")
public class BedAssignmentController {

    private final BedAssignmentService bedAssignmentService;

    @Autowired
    public BedAssignmentController(BedAssignmentService bedAssignmentService) {
        this.bedAssignmentService = bedAssignmentService;
    }

    @GetMapping
    public ResponseEntity<List<BedAssignment>> getAllAssignments() {
        List<BedAssignment> assignments = bedAssignmentService.getBedAssignments();
        return ResponseEntity.ok(assignments);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BedAssignment> getAssignmentById(@PathVariable Long id) {
        Optional<BedAssignment> assignment = bedAssignmentService.getBedAssignmentById(id);
        if (assignment.isPresent()) {
            return ResponseEntity.ok(assignment.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/current")
    public ResponseEntity<List<BedAssignment>> getCurrentAssignments() {
        List<BedAssignment> currentAssignments = bedAssignmentService.getCurrentAssignments();
        return ResponseEntity.ok(currentAssignments);
    }

    @PostMapping("/assign")
    public ResponseEntity<?> assignBed(@RequestBody BedAssignmentRequest request) {
        try {
            BedAssignment assignment = bedAssignmentService.assignBed(
                    request.getPatientId(),
                    request.getDepartment(),
                    request.getAssignedBy());
            return ResponseEntity.status(HttpStatus.CREATED).body(assignment);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    @PutMapping("/{id}/discharge")
    public ResponseEntity<?> dischargeBed(@PathVariable Long id, @RequestBody DischargeRequest request) {
        try {
            BedAssignment assignment = bedAssignmentService.dischargeBed(id, request.getDischargedBy());
            return ResponseEntity.ok(assignment);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    @PostMapping
    public ResponseEntity<BedAssignment> createAssignment(@RequestBody BedAssignment assignment) {
        BedAssignment savedAssignment = bedAssignmentService.addBedAssignment(assignment);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAssignment);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BedAssignment> updateAssignment(@PathVariable Long id,
            @RequestBody BedAssignment assignment) {
        Optional<BedAssignment> existingAssignment = bedAssignmentService.getBedAssignmentById(id);
        if (existingAssignment.isPresent()) {
            assignment.setId(id);
            BedAssignment updatedAssignment = bedAssignmentService.updateBedAssignment(assignment);
            return ResponseEntity.ok(updatedAssignment);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssignment(@PathVariable Long id) {
        Optional<BedAssignment> assignment = bedAssignmentService.getBedAssignmentById(id);
        if (assignment.isPresent()) {
            bedAssignmentService.deleteBedAssignment(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    public static class BedAssignmentRequest {
        private Long patientId;
        private String department;
        private String assignedBy;

        public Long getPatientId() {
            return patientId;
        }

        public void setPatientId(Long patientId) {
            this.patientId = patientId;
        }

        public String getDepartment() {
            return department;
        }

        public void setDepartment(String department) {
            this.department = department;
        }

        public String getAssignedBy() {
            return assignedBy;
        }

        public void setAssignedBy(String assignedBy) {
            this.assignedBy = assignedBy;
        }
    }

    public static class DischargeRequest {
        private String dischargedBy;

        public String getDischargedBy() {
            return dischargedBy;
        }

        public void setDischargedBy(String dischargedBy) {
            this.dischargedBy = dischargedBy;
        }
    }

    public static class ErrorResponse {
        private String message;

        public ErrorResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}