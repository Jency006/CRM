package com.investorhub.campaign;

import com.investorhub.user.UserRepository;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CampaignService {

    private final CampaignRepository campaignRepository;
    private final UserRepository userRepository;

    public CampaignService(CampaignRepository campaignRepository, UserRepository userRepository) {
        this.campaignRepository = campaignRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public CampaignDtos.Response create(CampaignDtos.CreateRequest request, Authentication authentication) {
        var creator = authentication == null
            ? null
            : userRepository.findByEmailIgnoreCase(authentication.getName()).orElse(null);
        Campaign campaign = new Campaign(
            request.name().trim(),
            request.description(),
            request.channel(),
            request.triggerType(),
            request.templateBody(),
            creator
        );
        return CampaignDtos.Response.from(campaignRepository.save(campaign));
    }

    @Transactional
    public CampaignDtos.Response activate(UUID id) {
        Campaign campaign = campaignRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Campaign not found: " + id));
        campaign.activate();
        return CampaignDtos.Response.from(campaign);
    }

    @Transactional
    public CampaignDtos.Response pause(UUID id) {
        Campaign campaign = campaignRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Campaign not found: " + id));
        campaign.pause();
        return CampaignDtos.Response.from(campaign);
    }

    @Transactional(readOnly = true)
    public Page<CampaignDtos.Response> list(Pageable pageable) {
        return campaignRepository.findAll(pageable).map(CampaignDtos.Response::from);
    }
}
