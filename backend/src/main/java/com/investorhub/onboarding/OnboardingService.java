package com.investorhub.onboarding;

import com.investorhub.investor.Investor;
import com.investorhub.investor.InvestorNotFoundException;
import com.investorhub.investor.InvestorRepository;
import com.investorhub.investor.InvestorStatus;
import com.investorhub.user.User;
import com.investorhub.user.UserRepository;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OnboardingService {

    private final OnboardingApplicationRepository applicationRepository;
    private final InvestorRepository investorRepository;
    private final UserRepository userRepository;

    public OnboardingService(
        OnboardingApplicationRepository applicationRepository,
        InvestorRepository investorRepository,
        UserRepository userRepository
    ) {
        this.applicationRepository = applicationRepository;
        this.investorRepository = investorRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public OnboardingDtos.Response submit(UUID investorId) {
        Investor investor = investorRepository.findById(investorId)
            .orElseThrow(() -> new InvestorNotFoundException(investorId));
        OnboardingApplication application = applicationRepository.findByInvestorId(investorId)
            .orElseGet(() -> new OnboardingApplication(investor));
        application.submit();
        investor.setStatus(InvestorStatus.ONBOARDING);
        return OnboardingDtos.Response.from(applicationRepository.save(application));
    }

    @Transactional
    public OnboardingDtos.Response approve(UUID applicationId, String reviewerEmail, OnboardingDtos.ReviewRequest request) {
        OnboardingApplication application = applicationRepository.findById(applicationId)
            .orElseThrow(() -> new OnboardingNotFoundException(applicationId));
        User reviewer = userRepository.findWithRolesByEmailIgnoreCase(reviewerEmail)
            .orElseThrow(() -> new IllegalStateException("Reviewer account not found"));
        application.approve(reviewer, normalizeNotes(request.notes()));
        application.getInvestor().setStatus(InvestorStatus.ACTIVE);
        return OnboardingDtos.Response.from(application);
    }

    @Transactional
    public OnboardingDtos.Response reject(UUID applicationId, String reviewerEmail, OnboardingDtos.ReviewRequest request) {
        OnboardingApplication application = applicationRepository.findById(applicationId)
            .orElseThrow(() -> new OnboardingNotFoundException(applicationId));
        User reviewer = userRepository.findWithRolesByEmailIgnoreCase(reviewerEmail)
            .orElseThrow(() -> new IllegalStateException("Reviewer account not found"));
        application.reject(reviewer, normalizeNotes(request.notes()));
        application.getInvestor().setStatus(InvestorStatus.REJECTED);
        return OnboardingDtos.Response.from(application);
    }

    @Transactional(readOnly = true)
    public OnboardingDtos.Response getById(UUID applicationId) {
        OnboardingApplication application = applicationRepository.findById(applicationId)
            .orElseThrow(() -> new OnboardingNotFoundException(applicationId));
        return OnboardingDtos.Response.from(application);
    }

    private String normalizeNotes(String notes) {
        return notes == null ? null : notes.trim();
    }
}
