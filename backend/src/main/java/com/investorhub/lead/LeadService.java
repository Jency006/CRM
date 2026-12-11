package com.investorhub.lead;

import java.util.UUID;
import com.investorhub.investor.Investor;
import com.investorhub.investor.InvestorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.investorhub.automation.LeadCreatedEvent;
import org.springframework.context.ApplicationEventPublisher;

@Service
public class LeadService {

    private final LeadRepository leadRepository;
    private final InvestorRepository investorRepository;
    private final ApplicationEventPublisher eventPublisher;

    public LeadService(
        LeadRepository leadRepository,
        InvestorRepository investorRepository,
        ApplicationEventPublisher eventPublisher
    ) {
        this.leadRepository = leadRepository;
        this.investorRepository = investorRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public LeadResponse create(LeadCreateRequest request) {
        Lead lead = new Lead(
            request.firstName().trim(),
            request.lastName().trim(),
            request.email().trim().toLowerCase(),
            request.phone(),
            request.source().trim(),
            request.consentMarketing()
        );
        Lead saved = leadRepository.save(lead);
        eventPublisher.publishEvent(new LeadCreatedEvent(saved.getId()));
        return LeadResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public LeadResponse getById(UUID id) {
        return leadRepository.findById(id)
            .map(LeadResponse::from)
            .orElseThrow(() -> new LeadNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public Page<LeadResponse> list(Pageable pageable) {
        return leadRepository.findAll(pageable).map(LeadResponse::from);
    }

    @Transactional
    public Investor convertToInvestor(UUID leadId) {
        Lead lead = leadRepository.findById(leadId)
            .orElseThrow(() -> new LeadNotFoundException(leadId));
        if (lead.getConvertedInvestor() != null) {
            throw new IllegalArgumentException("Lead has already been converted");
        }
        Investor investor = new Investor(
            lead.getFirstName(),
            lead.getLastName(),
            lead.getEmail(),
            lead.getPhone(),
            null
        );
        investor.setStatus(com.investorhub.investor.InvestorStatus.ONBOARDING);
        investor = investorRepository.save(investor);
        lead.convertTo(investor);
        return investor;
    }
}

