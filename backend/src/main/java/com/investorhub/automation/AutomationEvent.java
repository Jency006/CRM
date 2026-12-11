package com.investorhub.automation;

import com.investorhub.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "automation_events")
public class AutomationEvent extends BaseEntity {

    @Column(name = "event_key", nullable = false, unique = true, length = 255)
    private String eventKey;

    @Column(name = "event_type", nullable = false, length = 64)
    private String eventType;

    @Column(name = "entity_id")
    private UUID entityId;

    @Column(name = "processed_at")
    private OffsetDateTime processedAt;

    protected AutomationEvent() {
    }

    public AutomationEvent(String eventKey, String eventType, UUID entityId) {
        this.eventKey = eventKey;
        this.eventType = eventType;
        this.entityId = entityId;
    }

    public String getEventKey() { return eventKey; }
    public String getEventType() { return eventType; }
    public UUID getEntityId() { return entityId; }
    public OffsetDateTime getProcessedAt() { return processedAt; }
    public void markProcessed() { processedAt = OffsetDateTime.now(); }
}
