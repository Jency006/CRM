package com.investorhub.lead;

import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.investorhub.investor.Investor;
import com.investorhub.investor.InvestorDtos;

@RestController
@RequestMapping("/api/leads")
public class LeadController {

    private final LeadService leadService;

    public LeadController(LeadService leadService) {
        this.leadService = leadService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LeadResponse create(@Valid @RequestBody LeadCreateRequest request) {
        return leadService.create(request);
    }

    @GetMapping("/{id}")
    public LeadResponse getById(@PathVariable UUID id) {
        return leadService.getById(id);
    }

    @GetMapping
    public Page<LeadResponse> list(@PageableDefault(size = 20, sort = "createdAt") Pageable pageable) {
        return leadService.list(pageable);
    }

    @PostMapping("/{id}/convert")
    public InvestorDtos.Response convert(@PathVariable UUID id) {
        Investor investor = leadService.convertToInvestor(id);
        return InvestorDtos.Response.from(investor);
    }
}

