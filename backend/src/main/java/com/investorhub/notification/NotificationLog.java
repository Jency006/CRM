package com.investorhub.notification;

import com.investorhub.common.BaseEntity;
import com.investorhub.campaign.CampaignChannel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "notification_logs")
public class NotificationLog extends BaseEntity {

    @Column(name = "event_id", nullable = false)
    private UUID eventId;

    @Column(name = "recipient_address", nullable = false, length = 320)
    private String recipientAddress;

    @Enumerated(EnumType.STRING)
    @Column(name = "channel", nullable = false, length = 32)
    private CampaignChannel channel;

    @Column(name = "provider", nullable = false, length = 64)
    private String provider;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 32)
    private NotificationStatus status = NotificationStatus.PENDING;

    @Column(name = "attempt_count", nullable = false)
    private int attemptCount;

    @Column(name = "retry_count", nullable = false)
    private int retryCount;

    @Column(name = "provider_message_id")
    private String providerMessageId;

    @Column(name = "error_message", length = 2000)
    private String errorMessage;

    @Column(name = "next_retry_at")
    private OffsetDateTime nextRetryAt;

    protected NotificationLog() {
    }

    public NotificationLog(
        UUID eventId,
        String recipientAddress,
        CampaignChannel channel,
        String provider
    ) {
        this.eventId = eventId;
        this.recipientAddress = recipientAddress;
        this.channel = channel;
        this.provider = provider;
    }

    public void sent(String providerMessageId) {
        status = NotificationStatus.SENT;
        attemptCount++;
        providerMessageId = providerMessageId;
        nextRetryAt = null;
        errorMessage = null;
    }

    public void failed(String errorMessage, OffsetDateTime nextRetryAt) {
        status = nextRetryAt == null ? NotificationStatus.FAILED : NotificationStatus.RETRYING;
        attemptCount++;
        retryCount = status == NotificationStatus.RETRYING ? retryCount + 1 : retryCount;
        this.errorMessage = errorMessage;
        this.nextRetryAt = nextRetryAt;
    }

    public void suppressed() {
        status = NotificationStatus.SUPPRESSED;
    }

    public UUID getEventId() { return eventId; }
    public String getRecipientAddress() { return recipientAddress; }
    public CampaignChannel getChannel() { return channel; }
    public NotificationStatus getStatus() { return status; }
    public int getAttemptCount() { return attemptCount; }
}
