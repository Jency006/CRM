package com.investorhub.onboarding;

import java.util.UUID;

public class OnboardingNotFoundException extends RuntimeException {
    public OnboardingNotFoundException(UUID id) {
        super("Onboarding application not found: " + id);
    }
}
