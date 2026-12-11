package com.investorhub.onboarding;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvestorDocumentRepository extends JpaRepository<InvestorDocument, UUID> {
}
