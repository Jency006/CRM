package com.investorhub.campaign;

import com.investorhub.common.BaseEntity;
import com.investorhub.user.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "campaigns")
public class Campaign extends BaseEntity {

    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @Column(name = "description", length = 2000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "channel", nullable = false, length = 32)
    private CampaignChannel channel;

    @Enumerated(EnumType.STRING)
    @Column(name = "trigger_type", nullable = false, length = 64)
    private CampaignTrigger triggerType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 32)
    private CampaignStatus status = CampaignStatus.DRAFT;

    @Column(name = "template_body")
    private String templateBody;

    @ManyToOne
    @JoinColumn(name = "created_by_user_id")
    private User createdBy;

    protected Campaign() {
    }

    public Campaign(
        String name,
        String description,
        CampaignChannel channel,
        CampaignTrigger triggerType,
        String templateBody,
        User createdBy
    ) {
        this.name = name;
        this.description = description;
        this.channel = channel;
        this.triggerType = triggerType;
        this.templateBody = templateBody;
        this.createdBy = createdBy;
    }

    public void activate() { status = CampaignStatus.ACTIVE; }
    public void pause() { status = CampaignStatus.PAUSED; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public CampaignChannel getChannel() { return channel; }
    public CampaignTrigger getTriggerType() { return triggerType; }
    public CampaignStatus getStatus() { return status; }
    public String getTemplateBody() { return templateBody; }
}
