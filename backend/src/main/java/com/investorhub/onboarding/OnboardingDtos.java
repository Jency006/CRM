package com.investorhub.onboarding;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.OffsetDateTime;
import java.util.UUID;

public class OnboardingDtos {

    private OnboardingDtos() {
    }

    public record ReviewRequest(
        @Size(max = 2000) String notes
    ) {
    }

    public record Response(
        UUID id,
        UUID investorId,
        OnboardingStatus status,
        String reviewNotes,
        OffsetDateTime submittedAt,
        OffsetDateTime reviewedAt,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
    ) {
        public static Response from(OnboardingApplication application) {
            return new Response(
                application.getId(),
                application.getInvestor().getId(),
                application.getStatus(),
                application.getReviewNotes(),
                application.getSubmittedAt(),
                application.getReviewedAt(),
                application.getCreatedAt(),
                application.getUpdatedAt()
            );
        }
    }
}
