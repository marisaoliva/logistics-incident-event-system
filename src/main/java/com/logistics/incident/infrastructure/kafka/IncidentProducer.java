package com.logistics.incident.infrastructure.kafka;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class IncidentProducer {

    private static final String INCIDENTS_REPORTED_TOPIC = "incidents.reported";

    private final KafkaTemplate<String, IncidentReportedEvent> kafkaTemplate;

    public void publishIncidentReported(IncidentReportedEvent event) {
        kafkaTemplate.send(
                INCIDENTS_REPORTED_TOPIC,
                event.payload().incidentId(),
                event
        );
    }
}