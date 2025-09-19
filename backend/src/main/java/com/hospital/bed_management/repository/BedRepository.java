package com.hospital.bed_management.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hospital.bed_management.entity.Bed;
import com.hospital.bed_management.entity.BedStatus;

public interface BedRepository extends JpaRepository<Bed, Long> {

    public List<Bed> findByBedNumber(String bedNumber);

    public List<Bed> findByDepartment(String departmant);

    public List<Bed> findByFloor(Integer floor);

    public List<Bed> findByStatus(BedStatus status);

    public List<Bed> findByLastUpdated(LocalDateTime update);

    public List<Bed> findByDepartmentAndStatus(String departmant, BedStatus status);

}
