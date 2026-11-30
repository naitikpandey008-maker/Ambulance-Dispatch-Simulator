package com.ritik.ambulance.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ritik.ambulance.model.Hospital;
import com.ritik.ambulance.repository.HospitalRepository;

@Service
public class HospitalService {
    private final HospitalRepository repository;
    public HospitalService(HospitalRepository repository) { this.repository = repository; }
    public List<Hospital> all() { return repository.findAll(); }
}
