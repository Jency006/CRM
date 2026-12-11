package com.investorhub.onboarding;

import jakarta.validation.Valid;
import java.security.Principal;
import java.util.UUID;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/onboarding")
public class OnboardingController {

    private final OnboardingService onboardingService;

    public OnboardingController(OnboardingService onboardingService) {
        this.onboardingService = onboardingService;
    }

    @PostMapping("/investors/{investorId}/submit")
    public OnboardingDtos.Response submit(@PathVariable UUID investorId) {
        return onboardingService.submit(investorId);
    }

    @PostMapping("/{applicationId}/approve")
    public OnboardingDtos.Response approve(
        @PathVariable UUID applicationId,
        Principal principal,
        @Valid @RequestBody(required = false) OnboardingDtos.ReviewRequest request
    ) {
        return onboardingService.approve(applicationId, principal.getName(), request == null ? new OnboardingDtos.ReviewRequest(null) : request);
    }

    @PostMapping("/{applicationId}/reject")
    public OnboardingDtos.Response reject(
        @PathVariable UUID applicationId,
        Principal principal,
        @Valid @RequestBody(required = false) OnboardingDtos.ReviewRequest request
    ) {
        return onboardingService.reject(applicationId, principal.getName(), request == null ? new OnboardingDtos.ReviewRequest(null) : request);
    }

    @GetMapping("/{applicationId}")
    public OnboardingDtos.Response getById(@PathVariable UUID applicationId) {
        return onboardingService.getById(applicationId);
    }
}
