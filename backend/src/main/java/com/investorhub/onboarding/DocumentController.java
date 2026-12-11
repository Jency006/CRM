package com.investorhub.onboarding;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/onboarding")
public class DocumentController {

    private final OnboardingApplicationRepository applicationRepository;
    private final InvestorDocumentRepository documentRepository;
    private final Path storageRoot;

    public DocumentController(
        OnboardingApplicationRepository applicationRepository,
        InvestorDocumentRepository documentRepository,
        @Value("${app.document-storage}") String storageRoot
    ) {
        this.applicationRepository = applicationRepository;
        this.documentRepository = documentRepository;
        this.storageRoot = Path.of(storageRoot).toAbsolutePath().normalize();
    }

    @PostMapping(value = "/{applicationId}/documents", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public InvestorDocument upload(
        @PathVariable UUID applicationId,
        @RequestParam("documentType") String documentType,
        @RequestParam("file") MultipartFile file
    ) throws IOException {
        OnboardingApplication application = applicationRepository.findById(applicationId)
            .orElseThrow(() -> new OnboardingNotFoundException(applicationId));
        if (file.isEmpty()) {
            throw new IllegalArgumentException("Document file is empty");
        }

        Files.createDirectories(storageRoot);
        String storageKey = applicationId + "/" + UUID.randomUUID();
        Path destination = storageRoot.resolve(storageKey).normalize();
        Files.createDirectories(destination.getParent());
        Files.copy(file.getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);

        InvestorDocument document = new InvestorDocument(
            application,
            documentType.trim(),
            storageKey,
            file.getOriginalFilename(),
            file.getContentType(),
            file.getSize()
        );
        return documentRepository.save(document);
    }
}
