package com.investorhub.integration;

import com.investorhub.campaign.CampaignChannel;

public interface NotificationAdapter {
    CampaignChannel channel();
    NotificationResult send(String recipientAddress, String message);
}
