package com.tokenvault.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tokenvault.config.KafkaConfig;
import com.tokenvault.domain.DeadLetterEvent;
import com.tokenvault.event.CreditSettledEvent;
import com.tokenvault.repository.DeadLetterEventRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.DltHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class LedgerConsumer {

    private static final Logger log = LoggerFactory.getLogger(LedgerConsumer.class);

    private final ObjectMapper objectMapper;
    private final LedgerProcessingService ledgerProcessingService;
    private final DeadLetterEventRepository deadLetterEventRepository;

    public LedgerConsumer(
            ObjectMapper objectMapper,
            LedgerProcessingService ledgerProcessingService,
            DeadLetterEventRepository deadLetterEventRepository
    ) {
        this.objectMapper = objectMapper;
        this.ledgerProcessingService = ledgerProcessingService;
        this.deadLetterEventRepository = deadLetterEventRepository;
    }

    @RetryableTopic(
            attempts = "3",
            backoff = @Backoff(delay = 1000, multiplier = 2.0),
            dltTopicSuffix = "-dlt",
            autoCreateTopics = "true",
            kafkaTemplate = "kafkaTemplate"
    )
    @KafkaListener(topics = KafkaConfig.TOPIC_CREDIT_SETTLED, groupId = "ledger-group")
    public void onCreditSettled(String payload) throws Exception {
        CreditSettledEvent event = objectMapper.readValue(payload, CreditSettledEvent.class);

        if (event.eventId() == null || event.eventId().isBlank()
                || event.walletId() == null || event.walletId().isBlank()
                || event.reservationId() == null || event.reservationId().isBlank()
                || event.actualAmountMicros() == null) {
            throw new IllegalArgumentException("Malformed CreditSettledEvent payload: " + payload);
        }

        ledgerProcessingService.processCreditSettled(event);
    }

    @DltHandler
    public void handleDlt(
            String payload,
            @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
            @Header(name = KafkaHeaders.RECEIVED_KEY, required = false) String key,
            @Header(name = KafkaHeaders.EXCEPTION_MESSAGE, required = false) String errorMessage
    ) {
        log.error("Routing poison message to dead_letter_events from topic={} key={} payload={}",
                topic, key, payload);
        deadLetterEventRepository.save(new DeadLetterEvent(
                UUID.randomUUID().toString(),
                topic,
                key,
                payload,
                errorMessage != null ? errorMessage : "Failed after 3 retry attempts"
        ));
    }
}