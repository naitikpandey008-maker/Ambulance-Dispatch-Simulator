package com.ritik.ambulance.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.ritik.ambulance.model.Ambulance;
import com.ritik.ambulance.service.AmbulanceService;

@RestController
@RequestMapping("/api/ambulances")
@CrossOrigin(origins = "*")
public class AmbulanceController {
    private final AmbulanceService service;
    public AmbulanceController(AmbulanceService service) { this.service = service; }
    @GetMapping public List<Ambulance> all() { return service.all(); }
}
