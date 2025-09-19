package com.hospital.bed_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hospital.bed_management.entity.Bed;

public interface BedRepository extends JpaRepository<Bed, Long> {

}
