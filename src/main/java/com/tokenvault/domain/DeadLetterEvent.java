package com.tokenvault.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "dead_letter_events")
public class DeadLetterEvent {

    @Id
    @Column(name = "id", length = 64, nullable = false)
    private String id;

    @Column(name = "topic", length = 128, nullable = false)
    private String topic;

    @Column(name = "partition_key", length = 128)
    private String partitionKey;

    @Column(name = "payload", columnDefinition = "TEXT", nullable = false)
    private String payload;

    @Column(name = "error_message", columnDefinition = "TEXT")
    private String errorMessage;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected DeadLetterEvent() {
    }

    public DeadLetterEvent(String id, String topic, String partitionKey, String payload, String errorMessage) {
        this.id = id;
        this.topic = topic;
        this.partitionKey = partitionKey;
        this.payload = payload;
        this.errorMessage = errorMessage;
        this.createdAt = Instant.now();
    }

    public String getId() {
        return id;
    }

    public String getTopic() {
        return topic;
    }

    public String getPartitionKey() {
        return partitionKey;
    }

    public String getPayload() {
        return payload;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}