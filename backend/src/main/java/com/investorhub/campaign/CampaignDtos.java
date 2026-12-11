package com.investorhub.campaign;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.OffsetDateTime;
import java.util.UUID;

public class CampaignDtos {
    private CampaignDtos() {
    }

    public record CreateRequest(
        @NotBlank @Size(max = 200) String name,
        @Size(max = 2000) String description,
        @NotNull CampaignChannel channel,
        @NotNull CampaignTrigger triggerType,
        @Size(max = 10000) String templateBody
    ) {
    }

    public record Response(
        UUID id,
        String name,
        String description,
        CampaignChannel channel,
        CampaignTrigger triggerType,
        CampaignStatus status,
        String templateBody,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
    ) {
        public static Response from(Campaign campaign) {
            return new Response(
                campaign.getId(),
                campaign.getName(),
                campaign.getDescription(),
                campaign.getChannel(),
                campaign.getTriggerType(),
                campaign.getStatus(),
                campaign.getTemplateBody(),
                campaign.getCreatedAt(),
                campaign.getUpdatedAt()
            );
        }
    }
}
