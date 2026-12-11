package com.investorhub.notification;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationLogRepository extends JpaRepository<NotificationLog, UUID> {
    Optional<NotificationLog> findByEventIdAndRecipientAddressAndChannel(
        UUID eventId,
        String recipientAddress,
        com.investorhub.campaign.CampaignChannel channel
    );
}
