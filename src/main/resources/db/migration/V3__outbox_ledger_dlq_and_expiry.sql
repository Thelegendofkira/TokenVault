-- Loop 7: Add expires_at and EXPIRED status to reservations
ALTER TABLE reservations
    ADD COLUMN expires_at TIMESTAMP WITH TIME ZONE;

UPDATE reservations
SET expires_at = created_at
WHERE expires_at IS NULL;

ALTER TABLE reservations
    ALTER COLUMN expires_at SET NOT NULL;

ALTER TABLE reservations
    DROP CONSTRAINT IF EXISTS reservations_status_check;

ALTER TABLE reservations
    ADD CONSTRAINT chk_reservations_status CHECK (status IN ('RESERVED', 'SETTLED', 'EXPIRED'));

CREATE INDEX idx_reservations_status_expires_at ON reservations (status, expires_at);

-- Loop 5: Transactional Outbox table
CREATE TABLE outbox_events (
    id             VARCHAR(64)              PRIMARY KEY,
    aggregate_type VARCHAR(64)              NOT NULL,
    aggregate_id   VARCHAR(64)              NOT NULL,
    event_type     VARCHAR(64)              NOT NULL,
    topic          VARCHAR(128)             NOT NULL,
    partition_key  VARCHAR(64)              NOT NULL,
    payload        TEXT                     NOT NULL,
    status         VARCHAR(16)              NOT NULL DEFAULT 'UNSENT' CHECK (status IN ('UNSENT', 'SENT')),
    created_at     TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    sent_at        TIMESTAMP WITH TIME ZONE
);

CREATE INDEX idx_outbox_events_status_created_at ON outbox_events (status, created_at);

-- Loop 6: Idempotent consumer deduplication table
CREATE TABLE processed_events (
    event_id     VARCHAR(64)              PRIMARY KEY,
    processed_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Loop 6: Immutable audit ledger
CREATE TABLE ledger_entries (
    id             VARCHAR(64)              PRIMARY KEY,
    event_id       VARCHAR(64)              NOT NULL UNIQUE,
    reservation_id VARCHAR(64)              NOT NULL,
    wallet_id      VARCHAR(64)              NOT NULL,
    amount_micros  BIGINT                   NOT NULL,
    event_type     VARCHAR(64)              NOT NULL,
    created_at     TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_ledger_entries_wallet_id ON ledger_entries (wallet_id);

-- Loop 6: Total spent analytics per wallet
CREATE TABLE wallet_spend_analytics (
    wallet_id          VARCHAR(64)              PRIMARY KEY,
    total_spent_micros BIGINT                   NOT NULL DEFAULT 0,
    settlement_count   BIGINT                   NOT NULL DEFAULT 0,
    updated_at         TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Loop 6: Dead Letter Queue persistence
CREATE TABLE dead_letter_events (
    id            VARCHAR(64)              PRIMARY KEY,
    topic         VARCHAR(128)             NOT NULL,
    partition_key VARCHAR(128),
    payload       TEXT                     NOT NULL,
    error_message TEXT,
    created_at    TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);