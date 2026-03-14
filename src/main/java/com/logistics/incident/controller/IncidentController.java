package com.logistics.incident.controller;

import com.logistics.incident.application.service.IncidentService;
import com.logistics.incident.domain.model.IncidentStatus;
import com.logistics.incident.infrastructure.rest.CreateIncidentRequest;
import com.logistics.incident.infrastructure.rest.CreateIncidentResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/incidents")
@RequiredArgsConstructor
public class IncidentController {

    private final IncidentService incidentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreateIncidentResponse createIncident(@Valid @RequestBody CreateIncidentRequest request) {
        String incidentId = incidentService.createIncident(request);
        return new CreateIncidentResponse(incidentId, IncidentStatus.REPORTED.name());
    }
}