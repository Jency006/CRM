ALTER TABLE notification_logs
    ADD COLUMN IF NOT EXISTS retry_count INTEGER NOT NULL DEFAULT 0,
    ADD COLUMN IF NOT EXISTS last_error VARCHAR(2000);

CREATE TABLE IF NOT EXISTS automation_events (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    event_key VARCHAR(255) NOT NULL UNIQUE,
    event_type VARCHAR(64) NOT NULL,
    entity_id UUID,
    processed_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS suppression_entries (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    recipient_address VARCHAR(320) NOT NULL,
    channel VARCHAR(32),
    reason VARCHAR(255) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_suppression UNIQUE (recipient_address, channel)
);

CREATE INDEX IF NOT EXISTS idx_automation_events_type ON automation_events(event_type);
CREATE INDEX IF NOT EXISTS idx_suppression_address ON suppression_entries(recipient_address);
