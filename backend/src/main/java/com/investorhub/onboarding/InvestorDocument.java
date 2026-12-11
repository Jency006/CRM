package com.investorhub.onboarding;

import com.investorhub.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;

@Entity
@Table(name = "investor_documents")
public class InvestorDocument extends BaseEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "onboarding_application_id", nullable = false)
    private OnboardingApplication application;

    @Column(name = "document_type", nullable = false, length = 64)
    private String documentType;

    @Column(name = "storage_key", nullable = false, length = 1024)
    private String storageKey;

    @Column(name = "original_filename", nullable = false)
    private String originalFilename;

    @Column(name = "content_type", length = 127)
    private String contentType;

    @Column(name = "file_size_bytes")
    private long fileSizeBytes;

    @Enumerated(EnumType.STRING)
    @Column(name = "verification_status", nullable = false, length = 32)
    private DocumentVerificationStatus verificationStatus = DocumentVerificationStatus.PENDING;

    @Column(name = "uploaded_at", nullable = false)
    private OffsetDateTime uploadedAt;

    protected InvestorDocument() {
    }

    public InvestorDocument(
        OnboardingApplication application,
        String documentType,
        String storageKey,
        String originalFilename,
        String contentType,
        long fileSizeBytes
    ) {
        this.application = application;
        this.documentType = documentType;
        this.storageKey = storageKey;
        this.originalFilename = originalFilename;
        this.contentType = contentType;
        this.fileSizeBytes = fileSizeBytes;
        this.uploadedAt = OffsetDateTime.now();
    }

    public OnboardingApplication getApplication() { return application; }
    public String getDocumentType() { return documentType; }
    public String getStorageKey() { return storageKey; }
    public String getOriginalFilename() { return originalFilename; }
    public String getContentType() { return contentType; }
    public long getFileSizeBytes() { return fileSizeBytes; }
    public DocumentVerificationStatus getVerificationStatus() { return verificationStatus; }
}
