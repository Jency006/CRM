package com.investorhub.campaign;

import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/campaigns")
public class CampaignController {

    private final CampaignService campaignService;

    public CampaignController(CampaignService campaignService) {
        this.campaignService = campaignService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMIN') or hasRole('SALES')")
    public CampaignDtos.Response create(
        @Valid @RequestBody CampaignDtos.CreateRequest request,
        Authentication authentication
    ) {
        return campaignService.create(request, authentication);
    }

    @PostMapping("/{id}/activate")
    @PreAuthorize("hasRole('ADMIN') or hasRole('SALES')")
    public CampaignDtos.Response activate(@PathVariable UUID id) {
        return campaignService.activate(id);
    }

    @PostMapping("/{id}/pause")
    @PreAuthorize("hasRole('ADMIN') or hasRole('SALES')")
    public CampaignDtos.Response pause(@PathVariable UUID id) {
        return campaignService.pause(id);
    }

    @GetMapping
    public Page<CampaignDtos.Response> list(@PageableDefault(size = 20) Pageable pageable) {
        return campaignService.list(pageable);
    }
}
