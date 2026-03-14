package com.logistics.incident.application.service;

import com.logistics.incident.domain.model.IncidentStatus;
import com.logistics.incident.infrastructure.kafka.IncidentProducer;
import com.logistics.incident.infrastructure.kafka.IncidentReportedEvent;
import com.logistics.incident.infrastructure.persistence.IncidentEntity;
import com.logistics.incident.infrastructure.persistence.IncidentJpaRepository;
import com.logistics.incident.infrastructure.rest.CreateIncidentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class IncidentService {

    private final IncidentJpaRepository incidentJpaRepository;
    private final IncidentProducer incidentProducer;

    public String createIncident(CreateIncidentRequest request) {
        String incidentId = "INC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        OffsetDateTime now = OffsetDateTime.now();

        IncidentEntity incident = IncidentEntity.builder()
                .incidentId(incidentId)
                .type(request.getType())
                .severity(request.getSeverity())
                .status(IncidentStatus.REPORTED)
                .location(request.getLocation())
                .description(request.getDescription())
                .reportedAt(now)
                .updatedAt(now)
                .build();

        incidentJpaRepository.save(incident);

        IncidentReportedEvent event = new IncidentReportedEvent(
                UUID.randomUUID().toString(),
                "IncidentReported",
                UUID.randomUUID().toString(),
                now,
                new IncidentReportedEvent.Payload(
                        incidentId,
                        request.getType(),
                        request.getSeverity(),
                        request.getLocation(),
                        request.getDescription()
                )
        );

        incidentProducer.publishIncidentReported(event);

        return incidentId;
    }
}