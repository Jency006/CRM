package com.investorhub.investor;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.OffsetDateTime;
import java.util.UUID;

public class InvestorDtos {

    private InvestorDtos() {
    }

    public record CreateRequest(
        @NotBlank @Size(max = 100) String firstName,
        @NotBlank @Size(max = 100) String lastName,
        @Email @NotBlank @Size(max = 320) String email,
        @Size(max = 32) String phone,
        @Size(max = 100) String country
    ) {
    }

    public record UpdateRequest(
        @NotBlank @Size(max = 100) String firstName,
        @NotBlank @Size(max = 100) String lastName,
        @Size(max = 32) String phone,
        @Size(max = 100) String country
    ) {
    }

    public record Response(
        UUID id,
        String firstName,
        String lastName,
        String email,
        String phone,
        String country,
        InvestorStatus status,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
    ) {
        public static Response from(Investor investor) {
            return new Response(
                investor.getId(),
                investor.getFirstName(),
                investor.getLastName(),
                investor.getEmail(),
                investor.getPhone(),
                investor.getCountry(),
                investor.getStatus(),
                investor.getCreatedAt(),
                investor.getUpdatedAt()
            );
        }
    }
}
