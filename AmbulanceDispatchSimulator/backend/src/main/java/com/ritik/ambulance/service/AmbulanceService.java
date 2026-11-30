package com.ritik.ambulance.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ritik.ambulance.model.Ambulance;
import com.ritik.ambulance.repository.AmbulanceRepository;

@Service
public class AmbulanceService {
    private final AmbulanceRepository repository;
    public AmbulanceService(AmbulanceRepository repository) { this.repository = repository; }
    public List<Ambulance> all() { return repository.findAll(); }
}
