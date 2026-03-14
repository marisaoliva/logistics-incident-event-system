package com.logistics.incident.infrastructure.rest;

public record CreateIncidentResponse(
        String incidentId,
        String status
) {
}