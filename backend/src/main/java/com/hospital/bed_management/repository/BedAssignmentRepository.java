package com.hospital.bed_management.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.bed_management.entity.Bed;
import com.hospital.bed_management.entity.BedAssignment;
import com.hospital.bed_management.entity.Patient;

public interface BedAssignmentRepository extends JpaRepository<BedAssignment, Long> {

    public List<BedAssignment> findByPatient(Patient patient);

    public List<BedAssignment> findByBed(Bed bed);

    public List<BedAssignment> findByAssignmentDate(LocalDateTime assignmentDate);

    public List<BedAssignment> findByDischargeDate(LocalDateTime dischargeDate);

    public List<BedAssignment> findByAssignedBy(String AssignedBy);

    public List<BedAssignment> findByDischargeDateIsNull();

    public List<BedAssignment> findByDischargeDateIsNotNull();

}
