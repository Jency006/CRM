package com.investorhub.investor;

import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/investors")
public class InvestorController {

    private final InvestorService investorService;

    public InvestorController(InvestorService investorService) {
        this.investorService = investorService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InvestorDtos.Response create(@Valid @RequestBody InvestorDtos.CreateRequest request) {
        return investorService.create(request);
    }

    @GetMapping("/{id}")
    public InvestorDtos.Response getById(@PathVariable UUID id) {
        return investorService.getById(id);
    }

    @GetMapping
    public Page<InvestorDtos.Response> list(@PageableDefault(size = 20, sort = "createdAt") Pageable pageable) {
        return investorService.list(pageable);
    }

    @PutMapping("/{id}")
    public InvestorDtos.Response update(
        @PathVariable UUID id,
        @Valid @RequestBody InvestorDtos.UpdateRequest request
    ) {
        return investorService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        investorService.delete(id);
    }
}
