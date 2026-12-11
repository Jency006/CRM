package com.investorhub.automation;

import com.investorhub.campaign.Campaign;
import com.investorhub.campaign.CampaignRepository;
import com.investorhub.campaign.CampaignStatus;
import com.investorhub.campaign.CampaignTrigger;
import com.investorhub.integration.NotificationAdapter;
import com.investorhub.integration.NotificationResult;
import com.investorhub.lead.Lead;
import com.investorhub.lead.LeadRepository;
import com.investorhub.notification.NotificationLog;
import com.investorhub.notification.NotificationLogRepository;
import java.time.OffsetDateTime;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class LeadAutomationEngine {

    private final LeadRepository leadRepository;
    private final CampaignRepository campaignRepository;
    private final AutomationEventRepository automationEventRepository;
    private final NotificationLogRepository notificationLogRepository;
    private final SuppressionEntryRepository suppressionEntryRepository;
    private final Map<com.investorhub.campaign.CampaignChannel, NotificationAdapter> adapters;

    public LeadAutomationEngine(
        LeadRepository leadRepository,
        CampaignRepository campaignRepository,
        AutomationEventRepository automationEventRepository,
        NotificationLogRepository notificationLogRepository,
        SuppressionEntryRepository suppressionEntryRepository,
        List<NotificationAdapter> adapterList
    ) {
        this.leadRepository = leadRepository;
        this.campaignRepository = campaignRepository;
        this.automationEventRepository = automationEventRepository;
        this.notificationLogRepository = notificationLogRepository;
        this.suppressionEntryRepository = suppressionEntryRepository;
        this.adapters = new EnumMap<>(com.investorhub.campaign.CampaignChannel.class);
        adapterList.forEach(adapter -> this.adapters.put(adapter.channel(), adapter));
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void onLeadCreated(LeadCreatedEvent event) {
        Lead lead = leadRepository.findById(event.leadId()).orElse(null);
        if (lead == null) {
            return;
        }
        String eventKey = "LEAD_CREATED:" + lead.getId();
        if (automationEventRepository.findByEventKey(eventKey).isPresent()) {
            return;
        }
        AutomationEvent automationEvent = new AutomationEvent(
            eventKey,
            "LEAD_CREATED",
            lead.getId()
        );
        automationEvent = automationEventRepository.save(automationEvent);

        if (!lead.hasMarketingConsent()) {
            automationEvent.markProcessed();
            return;
        }

        List<Campaign> campaigns = campaignRepository.findByTriggerTypeAndStatus(
            CampaignTrigger.LEAD_CREATED,
            CampaignStatus.ACTIVE
        );
        for (Campaign campaign : campaigns) {
            executeCampaign(automationEvent, campaign, lead);
        }
        automationEvent.markProcessed();
    }

    private void executeCampaign(AutomationEvent event, Campaign campaign, Lead lead) {
        String recipient = lead.getEmail();
        if (suppressionEntryRepository.findActiveSuppression(recipient, campaign.getChannel()).isPresent()) {
            NotificationLog suppressed = new NotificationLog(
                event.getId(),
                recipient,
                campaign.getChannel(),
                "suppression"
            );
            suppressed.suppressed();
            notificationLogRepository.save(suppressed);
            return;
        }

        if (notificationLogRepository.findByEventIdAndRecipientAddressAndChannel(
            event.getId(),
            recipient,
            campaign.getChannel()
        ).isPresent()) {
            return;
        }

        NotificationAdapter adapter = adapters.get(campaign.getChannel());
        if (adapter == null) {
            return;
        }
        NotificationResult result = adapter.send(
            recipient,
            campaign.getTemplateBody() == null ? "" : campaign.getTemplateBody()
        );
        NotificationLog log = new NotificationLog(
            event.getId(),
            recipient,
            campaign.getChannel(),
            result.provider()
        );
        if (result.success()) {
            log.sent(result.providerMessageId());
        } else {
            log.failed(result.errorMessage(), OffsetDateTime.now().plusMinutes(5));
        }
        notificationLogRepository.save(log);
    }
}
