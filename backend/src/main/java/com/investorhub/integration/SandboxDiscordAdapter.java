package com.investorhub.integration;

import com.investorhub.campaign.CampaignChannel;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component
public class SandboxDiscordAdapter implements NotificationAdapter {
    @Override
    public CampaignChannel channel() { return CampaignChannel.DISCORD; }

    @Override
    public NotificationResult send(String recipientAddress, String message) {
        return NotificationResult.success("sandbox-discord", "sandbox-" + UUID.randomUUID());
    }
}
