package com.ritik.ambulance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CreateEmergencyRequest(
    @NotBlank String patientName,
    String phone,
    @NotBlank String description,
    @NotNull @Pattern(regexp = "CRITICAL|HIGH|MEDIUM|LOW") String priority,
    double latitude,
    double longitude
) {}
