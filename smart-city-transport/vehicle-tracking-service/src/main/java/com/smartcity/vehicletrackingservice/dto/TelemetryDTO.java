package com.smartcity.vehicletrackingservice.dto;

import jakarta.validation.constraints.*;
public record TelemetryDTO(
    @NotBlank String vehicleId,
    @NotBlank String ts,
    @NotNull Double lat,
    @NotNull Double lon,
    @NotNull Double speed,
    @NotNull Integer heading,
    @NotNull Integer accuracyM
) {}
