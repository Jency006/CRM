package com.investorhub.onboarding;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OnboardingApplicationRepository extends JpaRepository<OnboardingApplication, UUID> {
    Optional<OnboardingApplication> findByInvestorId(UUID investorId);
}
