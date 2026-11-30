package com.ritik.ambulance.model;

import java.time.LocalDateTime;
import jakarta.persistence.*;

@Entity
public class DispatchRecord {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long emergencyId;
    private Long ambulanceId;
    private Long hospitalId;
    private LocalDateTime dispatchedAt;
    private LocalDateTime completedAt;
    private String status;

    protected DispatchRecord() {}

    public DispatchRecord(Long emergencyId, Long ambulanceId, Long hospitalId) {
        this.emergencyId = emergencyId;
        this.ambulanceId = ambulanceId;
        this.hospitalId = hospitalId;
        this.dispatchedAt = LocalDateTime.now();
        this.status = "ACTIVE";
    }

    public Long getId() { return id; }
    public Long getEmergencyId() { return emergencyId; }
    public Long getAmbulanceId() { return ambulanceId; }
    public Long getHospitalId() { return hospitalId; }
    public LocalDateTime getDispatchedAt() { return dispatchedAt; }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public String getStatus() { return status; }
    public void complete() { this.completedAt = LocalDateTime.now(); this.status = "COMPLETED"; }
}
