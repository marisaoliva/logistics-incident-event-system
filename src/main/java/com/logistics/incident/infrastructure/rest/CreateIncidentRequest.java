package com.logistics.incident.infrastructure.rest;

import com.logistics.incident.domain.model.IncidentType;
import com.logistics.incident.domain.model.Severity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateIncidentRequest {

    @NotNull
    private IncidentType type;

    @NotNull
    private Severity severity;

    @NotBlank
    private String location;

    @NotBlank
    private String description;
}