package com.ritik.ambulance.model;

import jakarta.persistence.*;

@Entity
public class Hospital {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    private String address;
    private double latitude;
    private double longitude;
    private boolean active;
    private int availableBeds;

    protected Hospital() {}

    public Hospital(String name, String address, double latitude, double longitude, boolean active, int availableBeds) {
        this.name = name;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.active = active;
        this.availableBeds = availableBeds;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public boolean isActive() { return active; }
    public int getAvailableBeds() { return availableBeds; }
    public void setAvailableBeds(int availableBeds) { this.availableBeds = availableBeds; }
    public void setActive(boolean active) { this.active = active; }
}
