package com.ritik.ambulance.service;

import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ritik.ambulance.model.*;
import com.ritik.ambulance.repository.*;

@Service
public class DispatchService {
    private final EmergencyRepository emergencyRepository;
    private final AmbulanceRepository ambulanceRepository;
    private final HospitalRepository hospitalRepository;
    private final DispatchRecordRepository dispatchRepository;

    public DispatchService(EmergencyRepository emergencyRepository, AmbulanceRepository ambulanceRepository,
                           HospitalRepository hospitalRepository, DispatchRecordRepository dispatchRepository) {
        this.emergencyRepository = emergencyRepository;
        this.ambulanceRepository = ambulanceRepository;
        this.hospitalRepository = hospitalRepository;
        this.dispatchRepository = dispatchRepository;
    }

    public Emergency create(Emergency emergency) {
        return emergencyRepository.save(emergency);
    }

    @Transactional
    public Emergency dispatch(Long id) {
        Emergency emergency = emergencyRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Emergency not found: " + id));
        if (!"PENDING".equals(emergency.getStatus())) {
            throw new IllegalStateException("Only pending emergencies can be dispatched.");
        }

        List<Ambulance> available = ambulanceRepository.findByStatusIgnoreCase("AVAILABLE");
        Ambulance ambulance = available.stream()
            .min(Comparator.comparingDouble(a -> distanceKm(emergency.getLatitude(), emergency.getLongitude(),
                    a.getLatitude(), a.getLongitude())))
            .orElseThrow(() -> new IllegalStateException("No available ambulance."));
        Hospital hospital = hospitalRepository.findByActiveTrueAndAvailableBedsGreaterThan(0).stream()
            .min(Comparator.comparingDouble(h -> distanceKm(emergency.getLatitude(), emergency.getLongitude(),
                    h.getLatitude(), h.getLongitude())))
            .orElseThrow(() -> new IllegalStateException("No active hospital with available beds."));

        ambulance.setStatus("BUSY");
        emergency.setAmbulanceId(ambulance.getId());
        emergency.setHospitalId(hospital.getId());
        emergency.setStatus("DISPATCHED");
        hospital.setAvailableBeds(Math.max(0, hospital.getAvailableBeds() - 1));
        ambulanceRepository.save(ambulance);
        hospitalRepository.save(hospital);
        Emergency saved = emergencyRepository.save(emergency);
        dispatchRepository.save(new DispatchRecord(saved.getId(), ambulance.getId(), hospital.getId()));
        return saved;
    }

    @Transactional
    public Emergency complete(Long id) {
        Emergency emergency = emergencyRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Emergency not found: " + id));
        if (!"DISPATCHED".equals(emergency.getStatus())) {
            throw new IllegalStateException("Only dispatched emergencies can be completed.");
        }
        emergency.setStatus("COMPLETED");
        if (emergency.getAmbulanceId() != null) {
            ambulanceRepository.findById(emergency.getAmbulanceId()).ifPresent(a -> {
                a.setStatus("AVAILABLE");
                ambulanceRepository.save(a);
            });
        }
        if (emergency.getHospitalId() != null) {
            hospitalRepository.findById(emergency.getHospitalId()).ifPresent(h -> {
                h.setAvailableBeds(h.getAvailableBeds() + 1);
                hospitalRepository.save(h);
            });
        }
        dispatchRepository.findAll().stream()
            .filter(d -> d.getEmergencyId().equals(id) && "ACTIVE".equals(d.getStatus()))
            .findFirst().ifPresent(d -> { d.complete(); dispatchRepository.save(d); });
        return emergencyRepository.save(emergency);
    }

    public List<Emergency> allEmergencies() { return emergencyRepository.findAllByOrderByCreatedAtDesc(); }

    public static double distanceKm(double lat1, double lon1, double lat2, double lon2) {
        double earth = 6371.0;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
            + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
            * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        return earth * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }
}
