CREATE TABLE organizations (
    id         VARCHAR(64)              PRIMARY KEY,
    name       VARCHAR(255)             NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE wallets (
    wallet_id        VARCHAR(64)              PRIMARY KEY,
    organization_id  VARCHAR(64)              NOT NULL REFERENCES organizations(id),
    available_micros BIGINT                   NOT NULL CHECK (available_micros >= 0),
    reserved_micros  BIGINT                   NOT NULL DEFAULT 0 CHECK (reserved_micros >= 0),
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at       TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_wallets_organization_id ON wallets (organization_id);

CREATE TABLE reservations (
    reservation_id  VARCHAR(64)              PRIMARY KEY,
    wallet_id       VARCHAR(64)              NOT NULL REFERENCES wallets(wallet_id),
    reserved_micros BIGINT                   NOT NULL CHECK (reserved_micros > 0),
    settled_micros  BIGINT                   NOT NULL DEFAULT 0 CHECK (settled_micros >= 0),
    status          VARCHAR(16)              NOT NULL CHECK (status IN ('RESERVED', 'SETTLED')),
    created_at      TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_reservations_wallet_id ON reservations (wallet_id);

INSERT INTO organizations (id, name) VALUES ('default-org', 'Default Organization');