package com.hospital.bed_management.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.bed_management.entity.Bed;
import com.hospital.bed_management.entity.BedStatus;
import com.hospital.bed_management.repository.BedRepository;

@Service
public class BedService {

    private final BedRepository bedRepository;

    @Autowired
    public BedService(BedRepository bedRepository) {
        this.bedRepository = bedRepository;
    }

    public List<Bed> getBeds() {
        return bedRepository.findAll();
    }

    public Optional<Bed> getBedById(Long id) {
        return bedRepository.findById(id);
    }

    public List<Bed> getByBedNumber(String number) {
        return bedRepository.findByBedNumber(number);
    }

    public List<Bed> getByDepartment(String department) {
        return bedRepository.findByDepartment(department);
    }

    public List<Bed> getByFloor(Integer floor) {
        return bedRepository.findByFloor(floor);
    }

    public List<Bed> getByStatus(BedStatus status) {
        return bedRepository.findByStatus(status);
    }

    public List<Bed> getAvailableBeds() {
        return bedRepository.findByStatus(BedStatus.AVAILABLE);
    }

    public List<Bed> getAvailableBedsByDepartment(String department) {
        return bedRepository.findByDepartmentAndStatus(department, BedStatus.AVAILABLE);
    }

    public List<Bed> getByLastUpdated(LocalDateTime update) {
        return bedRepository.findByLastUpdated(update);
    }

    public Bed addBed(Bed bed) {
        bed.setLastUpdate(LocalDateTime.now());
        return bedRepository.save(bed);
    }

    public Bed updateBed(Bed bed) {
        bed.setLastUpdate(LocalDateTime.now());
        return bedRepository.save(bed);
    }

    public Bed updateBedStatus(Long bedId, BedStatus status) {
        Optional<Bed> bedOpt = bedRepository.findById(bedId);
        if (bedOpt.isPresent()) {
            Bed bed = bedOpt.get();
            bed.setStatus(status);
            bed.setLastUpdate(LocalDateTime.now());
            return bedRepository.save(bed);
        }
        throw new RuntimeException("Bed not found with id: " + bedId);
    }

    public void deleteBed(Long bedId) {
        bedRepository.deleteById(bedId);
    }

    public void deleteBed(Bed bed) {
        bedRepository.delete(bed);
    }
}