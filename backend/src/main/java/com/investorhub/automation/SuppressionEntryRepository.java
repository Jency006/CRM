package com.investorhub.automation;

import com.investorhub.campaign.CampaignChannel;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SuppressionEntryRepository extends JpaRepository<SuppressionEntry, java.util.UUID> {
    @Query("select s from SuppressionEntry s where lower(s.recipientAddress) = lower(:address) "
        + "and (s.channel is null or s.channel = :channel)")
    Optional<SuppressionEntry> findActiveSuppression(
        @Param("address") String address,
        @Param("channel") CampaignChannel channel
    );
}
