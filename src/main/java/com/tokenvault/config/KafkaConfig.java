package com.tokenvault.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    public static final String TOPIC_CREDIT_SETTLED = "credit.settled";
    public static final String TOPIC_RESERVATION_EXPIRED = "reservation.expired";

    @Bean
    public NewTopic creditSettledTopic() {
        return TopicBuilder.name(TOPIC_CREDIT_SETTLED)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic reservationExpiredTopic() {
        return TopicBuilder.name(TOPIC_RESERVATION_EXPIRED)
                .partitions(3)
                .replicas(1)
                .build();
    }
}