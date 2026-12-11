package com.investorhub.onboarding;

import com.investorhub.common.BaseEntity;
import com.investorhub.investor.Investor;
import com.investorhub.user.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;

@Entity
@Table(name = "onboarding_applications")
public class OnboardingApplication extends BaseEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "investor_id", nullable = false)
    private Investor investor;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 32)
    private OnboardingStatus status = OnboardingStatus.DRAFT;

    @ManyToOne
    @JoinColumn(name = "reviewed_by_user_id")
    private User reviewedBy;

    @Column(name = "review_notes", length = 2000)
    private String reviewNotes;

    @Column(name = "submitted_at")
    private OffsetDateTime submittedAt;

    @Column(name = "reviewed_at")
    private OffsetDateTime reviewedAt;

    protected OnboardingApplication() {
    }

    public OnboardingApplication(Investor investor) {
        this.investor = investor;
    }

    public void submit() {
        status = OnboardingStatus.PENDING;
        submittedAt = OffsetDateTime.now();
    }

    public void approve(User reviewer, String notes) {
        status = OnboardingStatus.APPROVED;
        reviewedBy = reviewer;
        reviewNotes = notes;
        reviewedAt = OffsetDateTime.now();
    }

    public void reject(User reviewer, String notes) {
        status = OnboardingStatus.REJECTED;
        reviewedBy = reviewer;
        reviewNotes = notes;
        reviewedAt = OffsetDateTime.now();
    }

    public Investor getInvestor() { return investor; }
    public OnboardingStatus getStatus() { return status; }
    public String getReviewNotes() { return reviewNotes; }
    public OffsetDateTime getSubmittedAt() { return submittedAt; }
    public OffsetDateTime getReviewedAt() { return reviewedAt; }
}
