package com.ritik.ambulance.model;

import java.time.LocalDateTime;
import jakarta.persistence.*;

@Entity
public class Emergency {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String patientName;
    private String phone;
    @Column(nullable = false)
    private String description;
    @Column(nullable = false)
    private String priority;
    @Column(nullable = false)
    private String status;
    private double latitude;
    private double longitude;
    private LocalDateTime createdAt;
    private Long ambulanceId;
    private Long hospitalId;

    protected Emergency() {}

    public Emergency(String patientName, String phone, String description, String priority, double latitude, double longitude) {
        this.patientName = patientName;
        this.phone = phone;
        this.description = description;
        this.priority = priority;
        this.latitude = latitude;
        this.longitude = longitude;
        this.status = "PENDING";
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getPatientName() { return patientName; }
    public String getPhone() { return phone; }
    public String getDescription() { return description; }
    public String getPriority() { return priority; }
    public String getStatus() { return status; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public Long getAmbulanceId() { return ambulanceId; }
    public Long getHospitalId() { return hospitalId; }
    public void setStatus(String status) { this.status = status; }
    public void setAmbulanceId(Long ambulanceId) { this.ambulanceId = ambulanceId; }
    public void setHospitalId(Long hospitalId) { this.hospitalId = hospitalId; }
}
