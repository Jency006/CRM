package com.investorhub.automation;

import com.investorhub.common.BaseEntity;
import com.investorhub.campaign.CampaignChannel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

@Entity
@Table(name = "suppression_entries")
public class SuppressionEntry extends BaseEntity {

    @Column(name = "recipient_address", nullable = false, length = 320)
    private String recipientAddress;

    @Enumerated(EnumType.STRING)
    @Column(name = "channel", length = 32)
    private CampaignChannel channel;

    @Column(name = "reason", nullable = false)
    private String reason;

    protected SuppressionEntry() {
    }

    public SuppressionEntry(String recipientAddress, CampaignChannel channel, String reason) {
        this.recipientAddress = recipientAddress;
        this.channel = channel;
        this.reason = reason;
    }
}
