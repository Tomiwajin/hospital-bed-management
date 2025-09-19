package com.hospital.bed_management.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hospital.bed_management.entity.Bed;
import com.hospital.bed_management.entity.BedStatus;
import com.hospital.bed_management.service.BedService;

@RestController
@RequestMapping("/api/v1/beds")
@CrossOrigin(origins = "*")
public class BedController {

    private final BedService bedService;

    @Autowired
    public BedController(BedService bedService) {
        this.bedService = bedService;
    }

    @GetMapping
    public ResponseEntity<List<Bed>> getAllBeds() {
        List<Bed> beds = bedService.getBeds();
        return ResponseEntity.ok(beds);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bed> getBedById(@PathVariable Long id) {
        Optional<Bed> bed = bedService.getBedById(id);
        if (bed.isPresent()) {
            return ResponseEntity.ok(bed.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/available")
    public ResponseEntity<List<Bed>> getAvailableBeds() {
        List<Bed> availableBeds = bedService.getAvailableBeds();
        return ResponseEntity.ok(availableBeds);
    }

    @GetMapping("/department/{department}")
    public ResponseEntity<List<Bed>> getBedsByDepartment(@PathVariable String department) {
        List<Bed> beds = bedService.getByDepartment(department);
        return ResponseEntity.ok(beds);
    }

    @GetMapping("/department/{department}/available")
    public ResponseEntity<List<Bed>> getAvailableBedsByDepartment(@PathVariable String department) {
        List<Bed> availableBeds = bedService.getAvailableBedsByDepartment(department);
        return ResponseEntity.ok(availableBeds);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Bed>> getBedsByStatus(@PathVariable BedStatus status) {
        List<Bed> beds = bedService.getByStatus(status);
        return ResponseEntity.ok(beds);
    }

    @GetMapping("/floor/{floor}")
    public ResponseEntity<List<Bed>> getBedsByFloor(@PathVariable Integer floor) {
        List<Bed> beds = bedService.getByFloor(floor);
        return ResponseEntity.ok(beds);
    }

    @PostMapping
    public ResponseEntity<Bed> createBed(@RequestBody Bed bed) {
        Bed savedBed = bedService.addBed(bed);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBed);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Bed> updateBed(@PathVariable Long id, @RequestBody Bed bed) {
        Optional<Bed> existingBed = bedService.getBedById(id);
        if (existingBed.isPresent()) {
            bed.setId(id);
            Bed updatedBed = bedService.updateBed(bed);
            return ResponseEntity.ok(updatedBed);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Bed> updateBedStatus(@PathVariable Long id, @RequestBody BedStatusRequest request) {
        try {
            Bed updatedBed = bedService.updateBedStatus(id, request.getStatus());
            return ResponseEntity.ok(updatedBed);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBed(@PathVariable Long id) {
        Optional<Bed> bed = bedService.getBedById(id);
        if (bed.isPresent()) {
            bedService.deleteBed(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    public static class BedStatusRequest {
        private BedStatus status;

        public BedStatus getStatus() {
            return status;
        }

        public void setStatus(BedStatus status) {
            this.status = status;
        }
    }
}