package com.logistics.incident.infrastructure.kafka;

import com.logistics.incident.domain.model.IncidentType;
import com.logistics.incident.domain.model.Severity;

import java.time.OffsetDateTime;

public record IncidentReportedEvent(
        String eventId,
        String eventType,
        String correlationId,
        OffsetDateTime occurredAt,
        Payload payload
) {
    public record Payload(
            String incidentId,
            IncidentType type,
            Severity severity,
            String location,
            String description
    ) {
    }
}