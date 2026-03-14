package com.logistics.incident.infrastructure.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic incidentsReportedTopic() {
        return new NewTopic("incidents.reported", 1, (short) 1);
    }
}