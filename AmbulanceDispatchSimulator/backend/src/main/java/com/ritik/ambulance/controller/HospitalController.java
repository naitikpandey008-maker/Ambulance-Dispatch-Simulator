package com.ritik.ambulance.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.ritik.ambulance.model.Hospital;
import com.ritik.ambulance.service.HospitalService;

@RestController
@RequestMapping("/api/hospitals")
@CrossOrigin(origins = "*")
public class HospitalController {
    private final HospitalService service;
    public HospitalController(HospitalService service) { this.service = service; }
    @GetMapping public List<Hospital> all() { return service.all(); }
}
