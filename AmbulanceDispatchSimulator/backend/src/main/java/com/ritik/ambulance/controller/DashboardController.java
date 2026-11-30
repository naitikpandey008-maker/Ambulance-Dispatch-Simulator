package com.ritik.ambulance.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.*;
import com.ritik.ambulance.repository.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {
    private final AmbulanceRepository ambulances;
    private final HospitalRepository hospitals;
    private final EmergencyRepository emergencies;
    public DashboardController(AmbulanceRepository ambulances, HospitalRepository hospitals, EmergencyRepository emergencies) {
        this.ambulances = ambulances;
        this.hospitals = hospitals;
        this.emergencies = emergencies;
    }
    @GetMapping
    public Map<String, Long> stats() {
        return Map.of(
            "totalAmbulances", ambulances.count(),
            "availableAmbulances", (long) ambulances.findByStatusIgnoreCase("AVAILABLE").size(),
            "busyAmbulances", (long) ambulances.findByStatusIgnoreCase("BUSY").size(),
            "totalHospitals", hospitals.count(),
            "totalEmergencies", emergencies.count(),
            "pendingEmergencies", emergencies.findAll().stream().filter(e -> "PENDING".equals(e.getStatus())).count(),
            "activeEmergencies", emergencies.findAll().stream().filter(e -> "DISPATCHED".equals(e.getStatus())).count(),
            "completedEmergencies", emergencies.findAll().stream().filter(e -> "COMPLETED".equals(e.getStatus())).count()
        );
    }
}
