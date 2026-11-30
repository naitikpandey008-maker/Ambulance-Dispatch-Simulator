package com.ritik.ambulance.controller;

import java.util.Map;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.ritik.ambulance.dto.CreateEmergencyRequest;
import com.ritik.ambulance.model.Emergency;
import com.ritik.ambulance.service.DispatchService;

@RestController
@RequestMapping("/api/emergencies")
@CrossOrigin(origins = "*")
public class EmergencyController {
    private final DispatchService service;
    public EmergencyController(DispatchService service) { this.service = service; }

    @GetMapping
    public java.util.List<Emergency> all() { return service.allEmergencies(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Emergency create(@Valid @RequestBody CreateEmergencyRequest request) {
        return service.create(new Emergency(request.patientName(), request.phone(), request.description(),
            request.priority(), request.latitude(), request.longitude()));
    }

    @PostMapping("/{id}/dispatch")
    public Emergency dispatch(@PathVariable Long id) { return service.dispatch(id); }

    @PostMapping("/{id}/complete")
    public Emergency complete(@PathVariable Long id) { return service.complete(id); }

    @ExceptionHandler({IllegalArgumentException.class, IllegalStateException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleRuntime(RuntimeException ex) {
        return Map.of("error", ex.getMessage());
    }
}
