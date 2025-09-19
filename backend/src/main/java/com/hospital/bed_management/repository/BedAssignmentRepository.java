package com.hospital.bed_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.bed_management.entity.BedAssignment;

public interface BedAssignmentRepository extends JpaRepository<BedAssignment, Long> {

}
