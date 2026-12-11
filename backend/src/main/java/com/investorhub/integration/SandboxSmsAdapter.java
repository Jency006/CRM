package com.investorhub.integration;

import com.investorhub.campaign.CampaignChannel;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component
public class SandboxSmsAdapter implements NotificationAdapter {
    @Override
    public CampaignChannel channel() {
        return CampaignChannel.SMS;
    }

    @Override
    public NotificationResult send(String recipientAddress, String message) {
        return NotificationResult.success("sandbox-sms", "sandbox-" + UUID.randomUUID());
    }
}
