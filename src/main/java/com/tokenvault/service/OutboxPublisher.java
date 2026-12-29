package com.tokenvault.service;

import com.tokenvault.domain.OutboxEvent;
import com.tokenvault.repository.OutboxEventRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class OutboxPublisher {

    private static final Logger log = LoggerFactory.getLogger(OutboxPublisher.class);

    private final OutboxEventRepository outboxEventRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public OutboxPublisher(
            OutboxEventRepository outboxEventRepository,
            KafkaTemplate<String, String> kafkaTemplate
    ) {
        this.outboxEventRepository = outboxEventRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Scheduled(fixedDelayString = "${tokenvault.outbox.poll-delay-ms:500}")
    @Transactional
    public int publishPendingEvents() {
        List<OutboxEvent> batch = outboxEventRepository.findUnsentBatchForUpdateSkipLocked();
        if (batch.isEmpty()) {
            return 0;
        }

        int published = 0;
        for (OutboxEvent event : batch) {
            try {
                // Partition key = walletId to guarantee per-wallet ordering in Kafka
                kafkaTemplate.send(event.getTopic(), event.getPartitionKey(), event.getPayload())
                        .get(5, TimeUnit.SECONDS);
                event.markSent();
                outboxEventRepository.save(event);
                published++;
            } catch (Exception ex) {
                log.warn("Kafka publish failed for outbox event {}: {}. Will retry on next poll.",
                        event.getId(), ex.getMessage());
                break;
            }
        }
        return published;
    }
}