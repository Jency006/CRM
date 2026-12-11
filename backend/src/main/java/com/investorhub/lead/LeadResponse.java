package com.investorhub.lead;

import java.time.OffsetDateTime;
import java.util.UUID;

public record LeadResponse(
    UUID id,
    String firstName,
    String lastName,
    String email,
    String phone,
    String source,
    LeadStatus status,
    boolean consentMarketing,
    OffsetDateTime createdAt,
    OffsetDateTime updatedAt
) {
    public static LeadResponse from(Lead lead) {
        return new LeadResponse(
            lead.getId(),
            lead.getFirstName(),
            lead.getLastName(),
            lead.getEmail(),
            lead.getPhone(),
            lead.getSource(),
            lead.getStatus(),
            lead.hasMarketingConsent(),
            lead.getCreatedAt(),
            lead.getUpdatedAt()
        );
    }
}

