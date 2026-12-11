package com.investorhub.integration;

import com.investorhub.campaign.CampaignChannel;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component
public class SandboxEmailAdapter implements NotificationAdapter {
    @Override
    public CampaignChannel channel() {
        return CampaignChannel.EMAIL;
    }

    @Override
    public NotificationResult send(String recipientAddress, String message) {
        return NotificationResult.success("sandbox-email", "sandbox-" + UUID.randomUUID());
    }
}
