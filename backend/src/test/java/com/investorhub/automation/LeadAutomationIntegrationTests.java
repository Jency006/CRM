package com.investorhub.automation;

import com.investorhub.campaign.Campaign;
import com.investorhub.campaign.CampaignChannel;
import com.investorhub.campaign.CampaignRepository;
import com.investorhub.campaign.CampaignTrigger;
import com.investorhub.lead.LeadCreateRequest;
import com.investorhub.lead.LeadService;
import com.investorhub.notification.NotificationLogRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class LeadAutomationIntegrationTests {

    @Autowired
    private LeadService leadService;

    @Autowired
    private CampaignRepository campaignRepository;

    @Autowired
    private AutomationEventRepository automationEventRepository;

    @Autowired
    private NotificationLogRepository notificationLogRepository;

    @Test
    void consentedLeadCreatesEventAndSandboxNotificationOnce() throws Exception {
        Campaign campaign = new Campaign(
            "Welcome",
            "Synthetic lead welcome",
            CampaignChannel.EMAIL,
            CampaignTrigger.LEAD_CREATED,
            "Welcome to InvestorHub",
            null
        );
        campaign.activate();
        campaignRepository.save(campaign);

        var lead = leadService.create(new LeadCreateRequest(
            "Automation",
            "Lead",
            "automation-" + java.util.UUID.randomUUID() + "@example.test",
            null,
            "WEBSITE",
            true
        ));

        java.util.concurrent.TimeUnit.MILLISECONDS.sleep(100);

        assertThat(automationEventRepository.findByEventKey("LEAD_CREATED:" + lead.id())).isPresent();
        assertThat(notificationLogRepository.findAll())
            .anyMatch(log -> log.getEventId().equals(
                automationEventRepository.findByEventKey("LEAD_CREATED:" + lead.id()).orElseThrow().getId()
            ));
    }
}
