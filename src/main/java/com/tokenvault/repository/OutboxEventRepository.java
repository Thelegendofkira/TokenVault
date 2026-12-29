package com.tokenvault.repository;

import com.tokenvault.domain.OutboxEvent;
import com.tokenvault.domain.OutboxStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OutboxEventRepository extends JpaRepository<OutboxEvent, String> {

    @Query(
            value = """
                    SELECT * FROM outbox_events
                    WHERE status = 'UNSENT'
                    ORDER BY created_at ASC
                    LIMIT 50
                    FOR UPDATE SKIP LOCKED
                    """,
            nativeQuery = true
    )
    List<OutboxEvent> findUnsentBatchForUpdateSkipLocked();

    long countByTopicAndStatus(String topic, OutboxStatus status);

    List<OutboxEvent> findByAggregateId(String aggregateId);
}