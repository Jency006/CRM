package com.investorhub.investor;

import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InvestorService {

    private final InvestorRepository investorRepository;

    public InvestorService(InvestorRepository investorRepository) {
        this.investorRepository = investorRepository;
    }

    @Transactional
    public InvestorDtos.Response create(InvestorDtos.CreateRequest request) {
        String email = request.email().trim().toLowerCase();
        if (investorRepository.findByEmailIgnoreCase(email).isPresent()) {
            throw new IllegalArgumentException("An investor already exists for this email");
        }
        Investor investor = new Investor(
            request.firstName().trim(),
            request.lastName().trim(),
            email,
            request.phone(),
            request.country()
        );
        return InvestorDtos.Response.from(investorRepository.save(investor));
    }

    @Transactional
    public InvestorDtos.Response update(UUID id, InvestorDtos.UpdateRequest request) {
        Investor investor = investorRepository.findById(id)
            .orElseThrow(() -> new InvestorNotFoundException(id));
        investor.update(
            request.firstName().trim(),
            request.lastName().trim(),
            request.phone(),
            request.country()
        );
        return InvestorDtos.Response.from(investor);
    }

    @Transactional(readOnly = true)
    public InvestorDtos.Response getById(UUID id) {
        Investor investor = investorRepository.findById(id)
            .orElseThrow(() -> new InvestorNotFoundException(id));
        return InvestorDtos.Response.from(investor);
    }

    @Transactional(readOnly = true)
    public Page<InvestorDtos.Response> list(Pageable pageable) {
        return investorRepository.findAll(pageable).map(InvestorDtos.Response::from);
    }

    @Transactional
    public void delete(UUID id) {
        if (!investorRepository.existsById(id)) {
            throw new InvestorNotFoundException(id);
        }
        investorRepository.deleteById(id);
    }
}
