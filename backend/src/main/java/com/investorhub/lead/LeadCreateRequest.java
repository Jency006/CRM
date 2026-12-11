package com.investorhub.lead;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LeadCreateRequest(
    @NotBlank @Size(max = 100) String firstName,
    @NotBlank @Size(max = 100) String lastName,
    @Email @NotBlank @Size(max = 320) String email,
    @Size(max = 32) String phone,
    @NotBlank @Size(max = 64) String source,
    boolean consentMarketing
) {
}

