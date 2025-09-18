package com.hospital.bed_management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
@Entity
@Table(name = "beds")
public class Bed {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Bed number is required")
    @Column(name = "bed_number", nullable = false, unique = true)
    private String bedNumber;

    @NotBlank(message = "department is required")
    @Column(name = "department", nullable = false)
    private String department;

    @NotNull(message = "floor is required")
    @Column(name = "floor", nullable = false)
    private Integer floor;

    @NotNull(message = "Bed status is required")
    @Column(name = "bed_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private BedStatus status;

    @NotNull(message = "Last Update is required")
    @Column(name = "last_update", nullable = false)
    private LocalDateTime lastUpdate;

    public Bed(String bedNumber,String department,Integer floor,BedStatus status){
        this.bedNumber = bedNumber;
        this.department = department;
        this.floor = floor;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBedNumber() {
        return bedNumber;
    }

    public void setBedNumber(String bedNumber) {
        this.bedNumber = bedNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Integer getFloor() {
        return floor;
    }

    public void setFloor(Integer floor) {
        this.floor = floor;
    }

    public BedStatus getStatus() {
        return status;
    }

    public void setStatus(BedStatus status) {
        this.status = status;
    }

    public LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public boolean isAvailable(){
        return this.status == BedStatus.AVAILABLE;
    }

}
