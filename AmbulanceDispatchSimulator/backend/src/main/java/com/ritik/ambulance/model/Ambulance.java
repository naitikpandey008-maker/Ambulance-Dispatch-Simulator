package com.ritik.ambulance.model;

import jakarta.persistence.*;

@Entity
public class Ambulance {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String code;
    @Column(nullable = false)
    private String driverName;
    @Column(nullable = false)
    private String status;
    private double latitude;
    private double longitude;

    protected Ambulance() {}

    public Ambulance(String code, String driverName, String status, double latitude, double longitude) {
        this.code = code;
        this.driverName = driverName;
        this.status = status;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getDriverName() { return driverName; }
    public String getStatus() { return status; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public void setDriverName(String driverName) { this.driverName = driverName; }
    public void setStatus(String status) { this.status = status; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
}
